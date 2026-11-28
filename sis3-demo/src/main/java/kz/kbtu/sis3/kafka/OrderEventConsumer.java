package kz.kbtu.sis3.kafka;

import kz.kbtu.sis3.config.KafkaConfig;
import kz.kbtu.sis3.model.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final Logger log = LoggerFactory.getLogger(OrderEventConsumer.class);

    @KafkaListener(topics = KafkaConfig.ORDERS_TOPIC)
    public void consume(OrderCreatedEvent event) {
        log.info("CONSUMER received: {}", event);
        if (event.amount() <= 0) {
            throw new IllegalArgumentException("Invalid amount: " + event.amount());
        }
        log.info("CONSUMER processed order {}", event.orderId());
    }

    @KafkaListener(topics = KafkaConfig.ORDERS_DLT, groupId = "sis3-dlt-group")
    public void consumeDeadLetter(OrderCreatedEvent event) {
        log.warn("DLT received failed event: {}", event);
    }
}
