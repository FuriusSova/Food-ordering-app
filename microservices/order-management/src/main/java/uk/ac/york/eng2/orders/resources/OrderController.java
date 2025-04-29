package uk.ac.york.eng2.orders.resources;

import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import uk.ac.york.cs.eng2.orders.productsapi.api.ProductsApi;
import uk.ac.york.cs.eng2.orders.productsapi.model.PricingRequestDTO;
import uk.ac.york.cs.eng2.orders.productsapi.model.PricingResponseDTO;
import uk.ac.york.eng2.orders.domain.*;
import uk.ac.york.eng2.orders.dto.*;
import uk.ac.york.eng2.orders.events.OrderEventProducer;
import uk.ac.york.eng2.orders.events.OrderPlacedEvent;
import uk.ac.york.eng2.orders.repository.*;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@ExecuteOn(TaskExecutors.BLOCKING)
@Controller("/orders")
public class OrderController {

    @Inject
    OrderRepository orderRepository;

    @Inject
    OrderItemRepository orderItemRepository;

    @Inject
    CustomerRepository customerRepository;

    @Inject
    OrderEventProducer orderEventProducer;

    @Inject
    private ProductsApi productsApi;

    @Get
    public List<OrderDTO> listAll() {
        return orderRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Get("/{id}")
    @Transactional
    public OrderDTO getById(Long id) {
        return orderRepository.findById(id)
                .map(this::toDto)
                .orElseThrow();
    }

    @Delete("/{id}")
    public HttpResponse<?> delete(Long id) {
        orderRepository.deleteById(id);
        return HttpResponse.noContent();
    }

    @Post
    @Transactional
    public HttpResponse<OrderDTO> placeOrder(@Body CreateOrderDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        PricingRequestDTO requestDTO = new PricingRequestDTO();
        Map<String, Integer> products = dto.getItems().entrySet().stream()
                .collect(Collectors.toMap(
                        entry -> String.valueOf(entry.getKey()), // Convert Long to String
                        Map.Entry::getValue                      // Keep the same value
                ));
        requestDTO.setItems(products);
        PricingResponseDTO pricing = productsApi.calculatePrice(requestDTO);

        Order order = new Order();
        order.setCustomer(customer);
        order.setDateCreated(Instant.now());
        order.setAddress(dto.getAddress());
        order.setTotalAmount(pricing.getTotal());
        order.setPaid(false);
        order.setDelivered(false);

        Set<OrderItem> items = new HashSet<>();
        for (Map.Entry<String, Integer> entry : dto.getItems().entrySet()) {
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProductId(Long.valueOf(entry.getKey()));
            item.setQuantity(entry.getValue());
            item.setUnitPrice(pricing.getUnitPrices().get(entry.getKey()));
            items.add(item);
        }

        order.setItems(items);

        Order savedOrder = orderRepository.save(order);

        orderItemRepository.saveAll(items);

        OrderPlacedEvent event = new OrderPlacedEvent();
        event.setOrderId(savedOrder.getId());
        event.setDate(Instant.now());
        event.setItems(products);

        orderEventProducer.sendOrderPlacedEvent(event);

        return HttpResponse.created(toDto(savedOrder));
    }

    private OrderDTO toDto(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setCustomerId(order.getCustomer().getId());
        dto.setAddress(order.getAddress());
        dto.setDateCreated(order.getDateCreated());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setPaid(order.isPaid());
        dto.setDelivered(order.isDelivered());

        if (order.getItems() != null) {
            Set<OrderItemDTO> items = order.getItems().stream()
                    .map(this::toItemDto)
                    .collect(Collectors.toSet());
            dto.setItems(items);
        }

        return dto;
    }

    private OrderItemDTO toItemDto(OrderItem item) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setProductId(item.getProductId());
        dto.setQuantity(item.getQuantity());
        dto.setUnitPrice(item.getUnitPrice());
        return dto;
    }
}
