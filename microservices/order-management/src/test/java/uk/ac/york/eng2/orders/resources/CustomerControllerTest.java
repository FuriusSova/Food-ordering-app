package uk.ac.york.eng2.orders.resources;

import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng2.orders.dto.CustomerDTO;
import uk.ac.york.eng2.orders.repository.CustomerRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest(transactional = false)
public class CustomerControllerTest {

    @Inject
    private CustomerClient customerClient;

    @Inject
    private CustomerRepository customerRepository;

    @BeforeEach
    public void setup() {
        customerRepository.deleteAll();
    }

    @Test
    void testCreateCustomer() {
        CustomerDTO dto = new CustomerDTO();
        dto.setFirstName("John");
        dto.setFamilyName("Doe");
        dto.setEmail("john.doe@example.com");

        var response = customerClient.createCustomer(dto);
        assertEquals(201, response.getStatus().getCode());
        assertNotNull(response.body().getId());
        assertEquals("John", response.body().getFirstName());
    }

    @Test
    void testListCustomers() {
        CustomerDTO dto = new CustomerDTO();
        dto.setFirstName("Jane");
        dto.setFamilyName("Smith");
        dto.setEmail("jane.smith@example.com");

        customerClient.createCustomer(dto);

        List<CustomerDTO> customers = customerClient.listCustomers();
        assertNotNull(customers);
        assertFalse(customers.isEmpty());
    }

    @Test
    void testGetCustomerById() {
        CustomerDTO dto = new CustomerDTO();
        dto.setFirstName("Alice");
        dto.setFamilyName("Wonderland");
        dto.setEmail("alice@example.com");

        var saved = customerClient.createCustomer(dto).body();

        CustomerDTO fetched = customerClient.getCustomer(saved.getId());
        assertNotNull(fetched);
        assertEquals("Alice", fetched.getFirstName());
    }

    @Test
    void testDeleteCustomer() {
        CustomerDTO dto = new CustomerDTO();
        dto.setFirstName("Bob");
        dto.setFamilyName("Builder");
        dto.setEmail("bob@example.com");

        var saved = customerClient.createCustomer(dto).body();

        var deleteResponse = customerClient.deleteCustomer(saved.getId());
        assertEquals(204, deleteResponse.getStatus().getCode());

        List<CustomerDTO> customers = customerClient.listCustomers();
        boolean stillExists = customers.stream().anyMatch(c -> c.getId().equals(saved.getId()));
        assertFalse(stillExists);
    }
}
