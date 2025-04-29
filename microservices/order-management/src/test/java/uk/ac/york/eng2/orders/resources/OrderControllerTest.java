package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.HttpResponse;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uk.ac.york.cs.eng2.orders.productsapi.api.ProductsApi;
import uk.ac.york.cs.eng2.orders.productsapi.model.ProductDTO;
import uk.ac.york.eng2.orders.domain.Customer;
import uk.ac.york.eng2.orders.dto.*;
import uk.ac.york.eng2.orders.repository.CustomerRepository;
import uk.ac.york.eng2.orders.repository.OrderItemRepository;
import uk.ac.york.eng2.orders.repository.OrderRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest(transactional = false)
public class OrderControllerTest {

    @Inject
    private CustomerRepository customerRepository;

    @Inject
    private OrderItemRepository orderItemRepository;

    @Inject
    private OrderRepository orderRepository;

    @Inject
    private OrderClient orderClient;

    @Inject
    private ProductsApi productsApi;

    private Long testCustomerId;
    private Long productId1;

    @BeforeEach
    public void setup() {
        orderItemRepository.deleteAll();
        orderRepository.deleteAll();
        customerRepository.deleteAll();

        Customer customer = new Customer();
        customer.setFirstName("John");
        customer.setFamilyName("Doe");
        customer.setEmail("john@example.com");
        testCustomerId = customerRepository.save(customer).getId();

        ProductDTO bread = new ProductDTO();
        bread.setName("Test Bread");
        bread.setUnitPrice(2.5);
        bread.setTags(List.of("bakery"));

        ProductDTO savedBread = productsApi.create(bread);
        productId1 = savedBread.getId();
    }

    @Test
    void testListOrders() {
        List<OrderDTO> orders = orderClient.listOrders();
        assertNotNull(orders);
    }

    @Test
    void testPlaceOrder() {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();
        createOrderDTO.setCustomerId(testCustomerId);
        createOrderDTO.setAddress("Delivery Street 5");

        Map<String, Integer> items = new HashMap<>();
        items.put(String.valueOf(productId1), 2);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderClient.placeOrder(createOrderDTO);
        assertEquals(201, response.getStatus().getCode());
        OrderDTO savedOrder = response.body();
        assertNotNull(savedOrder);
        assertEquals(testCustomerId, savedOrder.getCustomerId());
        assertEquals("Delivery Street 5", savedOrder.getAddress());
        assertFalse(savedOrder.isPaid());
    }

    @Test
    void testGetOrderById() {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();
        createOrderDTO.setCustomerId(testCustomerId);
        createOrderDTO.setAddress("Main Street 9");

        Map<String, Integer> items = new HashMap<>();
        items.put(String.valueOf(productId1), 1);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderClient.placeOrder(createOrderDTO);
        OrderDTO savedOrder = response.body();
        assertNotNull(savedOrder);

        OrderDTO fetched = orderClient.getOrder(savedOrder.getId());
        assertEquals(savedOrder.getId(), fetched.getId());
        assertEquals(savedOrder.getAddress(), fetched.getAddress());
    }

    @Test
    void testDeleteOrder() {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();
        createOrderDTO.setCustomerId(testCustomerId);
        createOrderDTO.setAddress("Delete Street 10");

        Map<String, Integer> items = new HashMap<>();
        items.put(String.valueOf(productId1), 1);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderClient.placeOrder(createOrderDTO);
        OrderDTO savedOrder = response.body();
        assertNotNull(savedOrder);

        HttpResponse<?> deleteResponse = orderClient.deleteOrder(savedOrder.getId());
        assertEquals(204, deleteResponse.getStatus().getCode());

        List<OrderDTO> orders = orderClient.listOrders();
        boolean stillExists = orders.stream().anyMatch(o -> o.getId().equals(savedOrder.getId()));
        assertFalse(stillExists);
    }
}