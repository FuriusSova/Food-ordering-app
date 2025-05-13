package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.HttpResponse;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;
import uk.ac.york.cs.eng2.orders.productsapi.api.ProductsApi;
import uk.ac.york.cs.eng2.orders.productsapi.model.PricingRequestDTO;
import uk.ac.york.cs.eng2.orders.productsapi.model.PricingResponseDTO;
import uk.ac.york.eng2.orders.domain.Customer;
import uk.ac.york.eng2.orders.dto.*;
import uk.ac.york.eng2.orders.repository.CustomerRepository;
import uk.ac.york.eng2.orders.repository.OrderItemRepository;
import uk.ac.york.eng2.orders.repository.OrderRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@MicronautTest(transactional = false)
public class OrderControllerTest {

    @Inject
    private CustomerRepository customerRepository;

    @Inject
    private OrderItemRepository orderItemRepository;

    @Inject
    private OrderRepository orderRepository;

    @Inject
    private OrderController orderController;

    private Long testCustomerId;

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
    }

    @Test
    void testListOrders() {
        List<OrderDTO> orders = orderController.listAll();
        assertNotNull(orders);
    }

    @Test
    void testPlaceOrder() {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();
        createOrderDTO.setCustomerId(testCustomerId);
        createOrderDTO.setAddress("Delivery Street 5");
        Map<String, Integer> items = new HashMap<>();
        items.put("1", 1);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderController.placeOrder(createOrderDTO);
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
        items.put("1", 1);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderController.placeOrder(createOrderDTO);
        OrderDTO savedOrder = response.body();
        assertNotNull(savedOrder);

        OrderDTO fetched = orderController.getById(savedOrder.getId());
        assertEquals(savedOrder.getId(), fetched.getId());
        assertEquals(savedOrder.getAddress(), fetched.getAddress());
    }

    @Test
    void testDeleteOrder() {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();
        createOrderDTO.setCustomerId(testCustomerId);
        createOrderDTO.setAddress("Delete Street 10");
        Map<String, Integer> items = new HashMap<>();
        items.put("1", 1);
        createOrderDTO.setItems(items);

        HttpResponse<OrderDTO> response = orderController.placeOrder(createOrderDTO);
        OrderDTO savedOrder = response.body();
        assertNotNull(savedOrder);

        HttpResponse<?> deleteResponse = orderController.delete(savedOrder.getId());
        assertEquals(204, deleteResponse.getStatus().getCode());

        List<OrderDTO> orders = orderController.listAll();
        boolean stillExists = orders.stream().anyMatch(o -> o.getId().equals(savedOrder.getId()));
        assertFalse(stillExists);
    }

    @MockBean(ProductsApi.class)
    protected ProductsApi mockProductsApi() {
        ProductsApi mock = Mockito.mock(ProductsApi.class);

        Map<String, Integer> mockItems = new HashMap<>();
        mockItems.put("1", 1);

        Map<String, Double> unitPrices = new HashMap<>();
        unitPrices.put("1", 2.5);
        PricingResponseDTO pricingResponse = new PricingResponseDTO(unitPrices, 5.0);

        PricingRequestDTO validRequest = new PricingRequestDTO();
        validRequest.setItems(mockItems);

        when(mock.calculatePrice(validRequest)).thenReturn(pricingResponse);
        return mock;
    }
}