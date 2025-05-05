package uk.ac.york.eng2.products.resources;

import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng2.products.domain.OrdersByDay;
import uk.ac.york.eng2.products.dto.*;
import uk.ac.york.eng2.products.repository.OrdersByDayRepository;
import uk.ac.york.eng2.products.repository.ProductRepository;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest(transactional = false)
public class ProductControllerTest {

    @Inject
    private ProductsClient productsClient;

    @Inject
    private ProductRepository productRepository;

    @Inject
    private OrdersByDayRepository ordersByDayRepository;

    @BeforeEach
    public void setup() {
        ordersByDayRepository.deleteAll();
        productRepository.deleteAll();
    }

    @Test
    void testCreateAndListProduct() {
        ProductDTO dto = new ProductDTO();
        dto.setName("Test Cake");
        dto.setUnitPrice(4.5);
        dto.setTags(Set.of("sweet", "cake"));

        ProductDTO created = productsClient.createProduct(dto).body();
        assertNotNull(created.getId());

        List<ProductDTO> products = productsClient.getProducts();
        assertTrue(products.stream().anyMatch(p -> "Test Cake".equals(p.getName())));
    }

    @Test
    void testUpdateProduct() {
        ProductDTO dto = new ProductDTO();
        dto.setName("Old Product");
        dto.setUnitPrice(5.0);
        dto.setTags(Set.of("initial"));

        ProductDTO created = productsClient.createProduct(dto).body();

        created.setName("Updated Product");
        created.setUnitPrice(7.0);
        created.setTags(Set.of("new-tag"));

        ProductDTO updated = productsClient.updateProduct(created.getId(), created).body();
        assertEquals("Updated Product", updated.getName());
        assertEquals(7.0, updated.getUnitPrice());
        assertTrue(updated.getTags().contains("new-tag"));
    }

    @Test
    void testDeleteProduct() {
        ProductDTO dto = new ProductDTO();
        dto.setName("Delete Me");
        dto.setUnitPrice(3.3);
        dto.setTags(Set.of("delete"));

        ProductDTO created = productsClient.createProduct(dto).body();
        productsClient.deleteProduct(created.getId());

        List<ProductDTO> products = productsClient.getProducts();
        assertTrue(products.stream().noneMatch(p -> p.getId().equals(created.getId())));
    }

    @Test
    void testCalculatePricing() {
        ProductDTO p1 = new ProductDTO();
        p1.setName("Product 1");
        p1.setUnitPrice(2.0);
        p1.setTags(Set.of("tag1"));

        ProductDTO p2 = new ProductDTO();
        p2.setName("Product 2");
        p2.setUnitPrice(3.0);
        p2.setTags(Set.of("tag2"));

        ProductDTO created1 = productsClient.createProduct(p1).body();
        ProductDTO created2 = productsClient.createProduct(p2).body();

        PricingRequestDTO request = new PricingRequestDTO();
        request.setItems(Map.of(String.valueOf(created1.getId()), 2, String.valueOf(created2.getId()), 1));

        PricingResponseDTO response = productsClient.calculatePricing(request);
        assertEquals(7.0, response.getTotal());
        assertEquals(2.0, response.getUnitPrices().get(String.valueOf(created1.getId())));
        assertEquals(3.0, response.getUnitPrices().get(String.valueOf(created2.getId())));
    }

    @Test
    void testGetOrdersByProductId() {
        // Create a product
        ProductDTO productDTO = new ProductDTO();
        productDTO.setName("Test Bread");
        productDTO.setUnitPrice(1.99);
        productDTO.setTags(Set.of("baked"));
        ProductDTO savedProduct = productsClient.createProduct(productDTO).body();

        // Create OrdersByDay entry manually
        OrdersByDayDTO record = new OrdersByDayDTO(
                savedProduct.getId(),
                Instant.now(),
                5
        );
        OrdersByDay entity = new OrdersByDay();
        entity.setProduct(productRepository.findById(savedProduct.getId()).orElseThrow());
        entity.setDay(record.getDay());
        entity.setCount(record.getCount());
        ordersByDayRepository.save(entity);

        List<OrdersByDayDTO> result = productsClient.getOrdersByProductId(savedProduct.getId());
        assertFalse(result.isEmpty());
        assertEquals(5, result.get(0).getCount());
        assertEquals(savedProduct.getId(), result.get(0).getProductId());
    }

    @Test
    void testGetOrdersByProductIdAndDay() {
        // Create a product
        ProductDTO productDTO = new ProductDTO();
        productDTO.setName("Test Pie");
        productDTO.setUnitPrice(3.49);
        productDTO.setTags(Set.of("fruit"));
        ProductDTO savedProduct = productsClient.createProduct(productDTO).body();

        OrdersByDay entity = new OrdersByDay();
        entity.setProduct(productRepository.findById(savedProduct.getId()).orElseThrow());
        entity.setDay(Instant.now().truncatedTo(ChronoUnit.DAYS));
        entity.setCount(10);
        OrdersByDay savedOrder = ordersByDayRepository.save(entity);

        OrdersByDayDTO stat = productsClient.getOrdersByProductIdAndDay(savedProduct.getId(), savedOrder.getDay().toString());
        assertNotNull(stat);
        assertEquals(10, stat.getCount());
        assertEquals(savedProduct.getId(), stat.getProductId());
    }
}
