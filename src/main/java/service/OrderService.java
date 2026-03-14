package service;

import domain.Order;
import exceptions.AppException;

public class OrderService {

    private final OrderRepository repository;
    private final OrderProcessorTemplate processor;

    public OrderService(OrderRepository repository, OrderProcessorTemplate processor) {
        this.repository = repository;
        this.processor = processor;
    }

    public void process(Order order) throws AppException {
        processor.process(order);
        repository.save(order);
    }
}