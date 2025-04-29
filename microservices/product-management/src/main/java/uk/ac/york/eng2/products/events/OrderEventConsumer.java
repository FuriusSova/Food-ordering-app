package uk.ac.york.eng2.products.events;

import io.micronaut.configuration.kafka.annotation.KafkaListener;
import io.micronaut.configuration.kafka.annotation.OffsetReset;
import io.micronaut.configuration.kafka.annotation.Topic;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uk.ac.york.eng2.products.domain.OrdersByDay;
import uk.ac.york.eng2.products.domain.Product;
import uk.ac.york.eng2.products.repository.OrdersByDayRepository;
import uk.ac.york.eng2.products.repository.ProductRepository;

import java.time.Instant;

@KafkaListener(
        groupId = "pm-group",
        threads = 2,
        offsetReset = OffsetReset.EARLIEST
)
public class OrderEventConsumer {

    @Inject
    ProductRepository productRepository;

    @Inject
    OrdersByDayRepository ordersByDayRepository;

    @Topic("order-placed")
    @Transactional
    public void receive(OrderPlacedEvent event) {
        Instant today = event.getDate();

        event.getItems().forEach((productId, quantity) -> {
            Product product = productRepository.findById(Long.valueOf(productId))
                    .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

            OrdersByDay record = ordersByDayRepository
                    .findByProductIdAndDay(product.getId(), today)
                    .orElseGet(() -> {
                        OrdersByDay newRecord = new OrdersByDay();
                        newRecord.setProduct(product);
                        newRecord.setDay(today);
                        newRecord.setCount(0);
                        return newRecord;
                    });

            record.setCount(record.getCount() + quantity);
            System.out.println(record.getId());
            ordersByDayRepository.save(record);
        });
    }
}
