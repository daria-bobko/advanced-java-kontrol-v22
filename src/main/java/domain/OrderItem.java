package domain;

import java.util.Objects;

public class OrderItem {

    private final String name;
    private final int quantity;
    private final Money price;

    public OrderItem(String name, int quantity, Money price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money total() {
        return price.multiply(quantity);
    }

    @Override
    public String toString() {
        return name + " x" + quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return quantity == orderItem.quantity && Objects.equals(name, orderItem.name) &&
                Objects.equals(price, orderItem.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, quantity, price);
    }
}