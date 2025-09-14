package conexiondb.model;

public class Order {
    private int orderId;
    private int customerId;
    private java.sql.Date orderDate;

    public int getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public java.sql.Date getOrderDate() { return orderDate; }

    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setOrderDate(java.sql.Date orderDate) { this.orderDate = orderDate; }
}
