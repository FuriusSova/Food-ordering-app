package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.http.client.annotation.Client;
import uk.ac.york.eng2.orders.dto.CreateOrderDTO;
import uk.ac.york.eng2.orders.dto.OrderDTO;

import java.util.List;

@Client("/orders")
public interface OrderClient {

    @Post
    HttpResponse<OrderDTO> placeOrder(@Body CreateOrderDTO dto);

    @Get
    List<OrderDTO> listOrders();

    @Get("/{id}")
    OrderDTO getOrder(@PathVariable Long id);

    @Delete("/{id}")
    HttpResponse<?> deleteOrder(@PathVariable Long id);
}
