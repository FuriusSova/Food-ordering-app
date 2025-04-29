package uk.ac.york.eng2.orders.events;

import io.micronaut.configuration.kafka.annotation.KafkaClient;
import io.micronaut.configuration.kafka.annotation.Topic;

@KafkaClient
public interface OrderEventProducer {

    @Topic(OrderTopicFactory.TOPIC_ORDER_PLACED)
    void sendOrderPlacedEvent(OrderPlacedEvent event);
}
