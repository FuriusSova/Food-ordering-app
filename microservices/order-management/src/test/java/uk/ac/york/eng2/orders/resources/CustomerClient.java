package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.http.client.annotation.Client;
import uk.ac.york.eng2.orders.dto.CustomerDTO;

import java.util.List;

@Client("/customers")
public interface CustomerClient {

    @Get
    List<CustomerDTO> listCustomers();

    @Post
    HttpResponse<CustomerDTO> createCustomer(@Body CustomerDTO dto);

    @Get("/{id}")
    CustomerDTO getCustomer(@PathVariable Long id);

    @Delete("/{id}")
    HttpResponse<?> deleteCustomer(@PathVariable Long id);
}

