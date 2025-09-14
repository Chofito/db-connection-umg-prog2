package conexiondb.model;

public class OrderItem {
    private int orderId;
    private int lineNo;
    private int productId;
    private double qty;
    private double unitPrice;

    public int getOrderId() { return orderId; }
    public int getLineNo() { return lineNo; }
    public int getProductId() { return productId; }
    public double getQty() { return qty; }
    public double getUnitPrice() { return unitPrice; }

    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setLineNo(int lineNo) { this.lineNo = lineNo; }
    public void setProductId(int productId) { this.productId = productId; }
    public void setQty(double qty) { this.qty = qty; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
}
