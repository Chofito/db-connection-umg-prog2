package conexiondb.service;

import conexiondb.OracleConnector;
import conexiondb.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    public void addCustomer(Customer customer) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "INSERT INTO customers (customer_id, full_name, email, created_at) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, customer.getCustomerId());
        ps.setString(2, customer.getFullName());
        ps.setString(3, customer.getEmail());
        ps.setDate(4, customer.getCreatedAt());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void updateCustomer(Customer customer) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "UPDATE customers SET full_name = ?, email = ?, created_at = ? WHERE customer_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, customer.getFullName());
        ps.setString(2, customer.getEmail());
        ps.setDate(3, customer.getCreatedAt());
        ps.setInt(4, customer.getCustomerId());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void deleteCustomer(int customerId) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "DELETE FROM customers WHERE customer_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, customerId);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public Customer getCustomer(int customerId) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "SELECT customer_id, full_name, email, created_at FROM customers WHERE customer_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, customerId);
        ResultSet rs = ps.executeQuery();
        Customer customer = null;
        if (rs.next()) {
            customer = new Customer();
            customer.setCustomerId(rs.getInt("customer_id"));
            customer.setFullName(rs.getString("full_name"));
            customer.setEmail(rs.getString("email"));
            customer.setCreatedAt(rs.getDate("created_at"));
        }
        rs.close();
        ps.close();
        conn.close();
        return customer;
    }

    public List<Customer> getAllCustomers() throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "SELECT customer_id, full_name, email, created_at FROM customers";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<Customer> customers = new ArrayList<>();
        while (rs.next()) {
            Customer customer = new Customer();
            customer.setCustomerId(rs.getInt("customer_id"));
            customer.setFullName(rs.getString("full_name"));
            customer.setEmail(rs.getString("email"));
            customer.setCreatedAt(rs.getDate("created_at"));
            customers.add(customer);
        }
        rs.close();
        st.close();
        conn.close();
        return customers;
    }
}
