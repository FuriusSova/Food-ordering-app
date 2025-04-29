package uk.ac.york.eng2.integration;

import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.*;
import uk.ac.york.cs.eng2.orders.ordersapi.api.CustomersApi;
import uk.ac.york.cs.eng2.orders.ordersapi.api.OrdersApi;
import uk.ac.york.cs.eng2.orders.ordersapi.model.CreateOrderDTO;
import uk.ac.york.cs.eng2.orders.ordersapi.model.CustomerDTO;
import uk.ac.york.cs.eng2.orders.ordersapi.model.OrderDTO;
import uk.ac.york.cs.eng2.orders.productsapi.api.ProductsApi;
import uk.ac.york.cs.eng2.orders.productsapi.model.OrdersByDayDTO;
import uk.ac.york.cs.eng2.orders.productsapi.model.ProductDTO;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderPlacementTest {

    @Inject
    ProductsApi productsApi;

    @Inject
    OrdersApi ordersApi;

    @Inject
    CustomersApi customersApi;

    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_INSTANT;
    static Long productId1;
    static Long productId2;
    static Long customerId;

    @Test
    @Order(1)
    void createCustomerAndProducts() {
        // Create Customer
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFirstName("Eve");
        customerDTO.setFamilyName("Test");
        customerDTO.setEmail("eve@test.com");

        CustomerDTO createdCustomer = customersApi.create(customerDTO);
        assertNotNull(createdCustomer.getId());
        customerId = createdCustomer.getId();

        // Create Products
        ProductDTO p1 = new ProductDTO();
        p1.setName("Croissant");
        p1.setUnitPrice(2.5);
        p1.setTags(List.of("pastry"));

        ProductDTO p2 = new ProductDTO();
        p2.setName("Muffin");
        p2.setUnitPrice(3.0);
        p2.setTags(List.of("baked"));

        ProductDTO saved1 = productsApi.create(p1);
        ProductDTO saved2 = productsApi.create(p2);

        productId1 = saved1.getId();
        productId2 = saved2.getId();

        assertNotNull(productId1);
        assertNotNull(productId2);
    }

    @Test
    @Order(2)
    void placeOrderViaOrdersApi() {
        CreateOrderDTO orderDTO = new CreateOrderDTO();
        orderDTO.setCustomerId(customerId);
        orderDTO.setAddress("Test Street 42");

        Map<String, Integer> items = new HashMap<>();
        items.put(String.valueOf(productId1), 2); // Croissant x2
        items.put(String.valueOf(productId2), 1); // Muffin x1

        orderDTO.setItems(items);

        OrderDTO result = ordersApi.placeOrder(orderDTO);

        assertNotNull(result.getId());
        assertEquals("Test Street 42", result.getAddress());
        assertEquals(8.0, result.getTotalAmount());
        assertEquals(2, result.getItems().size());
    }

    @Test
    @Order(3)
    void verifyOrderStatsInPM() throws InterruptedException {
        Thread.sleep(1500); // Wait for Kafka propagation

        List<OrdersByDayDTO> stats = productsApi.getOrdersByProductId(productId1);
        assertNotNull(stats);
        assertFalse(stats.isEmpty());

        OrdersByDayDTO today = stats.stream()
                .filter(s -> formatter.format(s.getDay()).equals(formatter.format(Instant.now().truncatedTo(ChronoUnit.DAYS))))
                .findFirst()
                .orElseThrow();

        assertEquals(productId1, today.getProductId());
        assertTrue(today.getCount() >= 2);
    }
}
