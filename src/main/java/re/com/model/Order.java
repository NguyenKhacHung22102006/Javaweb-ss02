package re.com.model;

import java.util.Date;

public class Order {
    private final int id;
    private final String productName;
    private final double totalPrice;
    private final Date orderDate;

    public Order(int id, String productName, double totalPrice, Date orderDate) {
        this.id = id;
        this.productName = productName;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
    }

    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Date getOrderDate() {
        return orderDate;
    }
}
