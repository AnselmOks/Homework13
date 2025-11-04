import java.util.Objects;
import java.util.Arrays;

public class Order {

    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Покупатель: " + customer + ", корзина: " + Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        if (order.basket.length != basket.length) {
            return false;
        }
        boolean basketsEquals = true;
        for (int i = 0; i < order.basket.length; i++) {
            if (order.basket[i] == null) {
                basketsEquals = false;
                break;
            } else if (!order.basket[i].equals(basket[i])) {
                basketsEquals = false;
                break;
            }
        }
        return Objects.equals(customer, order.customer) && basketsEquals;
    }

}
