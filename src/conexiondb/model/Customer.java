package conexiondb.model;

public class Customer {
    private int customerId;
    private String fullName;
    private String email;
    private java.sql.Date createdAt;

    public int getCustomerId() { return customerId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public java.sql.Date getCreatedAt() { return createdAt; }

    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setCreatedAt(java.sql.Date createdAt) { this.createdAt = createdAt; }
}
