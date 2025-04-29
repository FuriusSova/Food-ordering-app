package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uk.ac.york.eng2.orders.domain.Customer;
import uk.ac.york.eng2.orders.dto.CustomerDTO;
import uk.ac.york.eng2.orders.repository.CustomerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Controller("/customers")
public class CustomerController {

    @Inject
    CustomerRepository customerRepository;

    @Get
    @Transactional
    public List<CustomerDTO> listAll() {
        return customerRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Post
    @Transactional
    public HttpResponse<CustomerDTO> create(@Body CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setFirstName(dto.getFirstName());
        customer.setFamilyName(dto.getFamilyName());
        customer.setEmail(dto.getEmail());

        Customer saved = customerRepository.save(customer);
        return HttpResponse.created(toDto(saved));
    }

    @Get("/{id}")
    @Transactional
    public CustomerDTO getById(Long id) {
        return customerRepository.findById(id)
                .map(this::toDto)
                .orElseThrow();
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        customerRepository.deleteById(id);
        return HttpResponse.noContent();
    }

    private CustomerDTO toDto(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setFirstName(customer.getFirstName());
        dto.setFamilyName(customer.getFamilyName());
        dto.setEmail(customer.getEmail());
        return dto;
    }
}
