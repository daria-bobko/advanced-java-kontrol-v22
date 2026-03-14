package domain;

public class Order {

    private final String id;
    private final Email email;
    private final OrderItem[] items;
    private OrderStatus status;

    public Order(String id, Email email, OrderItem[] items) {
        this.id = id;
        this.email = email;
        this.items = items.clone();
        this.status = OrderStatus.CREATED;
    }

    public OrderItem[] items() {
        return items.clone();
    }

    public int totalItems() {
        int total = 0;
        for (OrderItem item : items) {
            total += item.getQuantity();
        }
        return total;
    }


    public void markOrderPaid() {
        status = OrderStatus.PAID;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public enum OrderStatus {
        CREATED,
        PAID,
        COMPLETED,
        CANCELLED
    }
}