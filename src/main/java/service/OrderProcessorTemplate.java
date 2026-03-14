package service;

import domain.Money;
import domain.Order;
import domain.OrderItem;
import exceptions.AppException;
import exceptions.InvalidAddressException;
import exceptions.PaymentException;
import exceptions.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import payments.PaymentMethod;

public abstract class OrderProcessorTemplate {
    private static final Logger log = LoggerFactory.getLogger(OrderProcessorTemplate.class);
    protected final PaymentMethod payment;

    public OrderProcessorTemplate(PaymentMethod payment) {
        this.payment = payment;
    }

    public final void process(Order order) throws AppException {

        log.info("Start processing order:" );
        try {
            validateDeliveryAddress(order);
            validate(order);
            Money total = calculate(order);
            log.info("Calculated total for your order: " + total);
            payment.pay(total);
            complete(order);
            log.info("order completed");

        } catch (InvalidAddressException e) {
            log.warn("Address is totally wrong : ", e.getMessage());
            throw e;
        } catch (ValidationException e) {
            log.error("Validation failed: " + e.getMessage());
            throw e;
        } catch (PaymentException e) {
            log.error("Payment failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error: " + e.getMessage(), e);
            throw new AppException("An unexpected error occurred while processing the order", e);
        }

    }

    protected abstract void validate(Order order) throws ValidationException;

    protected abstract void validateDeliveryAddress(Order order) throws InvalidAddressException;

    protected Money calculate(Order order) {
        double total = 0;
        for (OrderItem item : order.items()) {
            total += item.total().getAmount();
        }
        if (order.totalItems() >= 10) {
            total *= 0.88; // 12% discount
        }
        return new Money(total);
    }

    protected void complete(Order order) {
        order.markOrderPaid();
    }
}