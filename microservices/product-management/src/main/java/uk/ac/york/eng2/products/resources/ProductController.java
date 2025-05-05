package uk.ac.york.eng2.products.resources;

import io.micronaut.http.annotation.Controller;

import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;
import uk.ac.york.eng2.products.domain.OrdersByDay;
import uk.ac.york.eng2.products.domain.Product;
import uk.ac.york.eng2.products.domain.Tag;
import uk.ac.york.eng2.products.dto.OrdersByDayDTO;
import uk.ac.york.eng2.products.dto.PricingRequestDTO;
import uk.ac.york.eng2.products.dto.PricingResponseDTO;
import uk.ac.york.eng2.products.dto.ProductDTO;
import uk.ac.york.eng2.products.repository.OrdersByDayRepository;
import uk.ac.york.eng2.products.repository.ProductRepository;
import uk.ac.york.eng2.products.repository.TagRepository;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@io.swagger.v3.oas.annotations.tags.Tag(name="products")
@Controller("/products")
public class ProductController {

    @Inject
    ProductRepository productRepository;

    @Inject
    TagRepository tagRepository;

    @Inject
    OrdersByDayRepository ordersByDayRepository;

    @Get
    @Transactional
    public List<ProductDTO> listAll() {
        return productRepository.findAll().stream().map(this::toDto).toList();
    }

    @Post
    @Transactional
    public HttpResponse<ProductDTO> create(@Body ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setUnitPrice(dto.getUnitPrice());
        product.setTags(fetchOrCreateTags(dto.getTags()));
        Product saved = productRepository.save(product);
        return HttpResponse.created(toDto(saved));
    }

    @Put("/{id}")
    @Transactional
    public HttpResponse<ProductDTO> update(Long id, @Body ProductDTO dto) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setName(dto.getName());
        product.setUnitPrice(dto.getUnitPrice());
        product.setTags(fetchOrCreateTags(dto.getTags()));
        return HttpResponse.ok(toDto(productRepository.update(product)));
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        productRepository.deleteById(id);
        return HttpResponse.noContent();
    }

    @Get("/orders-by-day/{productId}")
    public List<OrdersByDayDTO> getOrdersByProductId(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        return ordersByDayRepository.findAllByProductId(product.getId()).stream()
                .map(o -> new OrdersByDayDTO(
                        product.getId(),
                        o.getDay(),
                        o.getCount()))
                .toList();
    }

    @Get("/orders-by-day/{productId}/{day}")
    public OrdersByDayDTO getOrdersByProductIdAndDay(Long productId, String day) {
        Instant date = Instant.parse(day);
        OrdersByDay record = ordersByDayRepository.findByProductIdAndDay(productId, date)
                .orElseThrow();
        return new OrdersByDayDTO(productId, date, record.getCount());
    }

    @Post("/pricing")
    @Transactional
    public PricingResponseDTO calculatePrice(@Body PricingRequestDTO request) {
        double total = 0;
        Map<String, Double> unitPrices = new HashMap<>();
        for (Map.Entry<String, Integer> entry : request.getItems().entrySet()) {
            Product product = productRepository.findById(Long.parseLong(entry.getKey())).orElseThrow();
            unitPrices.put(String.valueOf(product.getId()), product.getUnitPrice());
            total += product.getUnitPrice() * entry.getValue();
        }
        return new PricingResponseDTO(unitPrices, total);
    }

    private Set<Tag> fetchOrCreateTags(Set<String> names) {
        Set<Tag> tags = new HashSet<>();
        for (String name : names) {
            Tag tag = tagRepository.findByName(name).orElseGet(() -> {
                Tag newTag = new Tag();
                newTag.setName(name);
                return tagRepository.save(newTag);
            });
            tags.add(tag);
        }
        return tags;
    }

    private ProductDTO toDto(Product p) {
        Set<String> tagNames = p.getTags().stream().map(Tag::getName).collect(Collectors.toSet());
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setUnitPrice(p.getUnitPrice());
        dto.setTags(tagNames);
        return dto;
    }
}