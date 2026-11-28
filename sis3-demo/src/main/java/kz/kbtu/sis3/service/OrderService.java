package kz.kbtu.sis3.service;

import kz.kbtu.sis3.kafka.OrderEventProducer;
import kz.kbtu.sis3.model.CreateOrderRequest;
import kz.kbtu.sis3.model.Order;
import kz.kbtu.sis3.model.OrderCreatedEvent;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();
    private final OrderEventProducer producer;

    public OrderService(OrderEventProducer producer) {
        this.producer = producer;
    }

    public Order create(CreateOrderRequest request) {
        Order order = new Order(idGenerator.incrementAndGet(), request.product(), request.amount());
        orders.put(order.id(), order);
        producer.send(new OrderCreatedEvent(order.id(), order.product(), order.amount()));
        return order;
    }

    @Cacheable(value = "orders", unless = "#result == null")
    public Order getById(Long id) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return orders.get(id);
    }

    public List<Order> getAll() {
        return new ArrayList<>(orders.values());
    }
}
