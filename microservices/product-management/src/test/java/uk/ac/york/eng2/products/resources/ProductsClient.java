package uk.ac.york.eng2.products.resources;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.http.client.annotation.Client;
import uk.ac.york.eng2.products.dto.*;

import java.util.List;

@Client("/products")
public interface ProductsClient {

    @Get
    List<ProductDTO> getProducts();

    @Post
    HttpResponse<ProductDTO> createProduct(@Body ProductDTO dto);

    @Put("/{id}")
    HttpResponse<ProductDTO> updateProduct(@PathVariable Long id, @Body ProductDTO dto);

    @Delete("/{id}")
    HttpResponse<?> deleteProduct(@PathVariable Long id);

    @Get("/orders-by-day/{productId}")
    List<OrdersByDayDTO> getOrdersByProductId(@PathVariable Long productId);

    @Get("/orders-by-day/{productId}/{day}")
    OrdersByDayDTO getOrdersByProductIdAndDay(@PathVariable Long productId, @PathVariable String day);

    @Post("/pricing")
    PricingResponseDTO calculatePricing(@Body PricingRequestDTO request);
}
