package conexiondb.service;

import conexiondb.OracleConnector;
import conexiondb.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductService {
    public void addProduct(Product product) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "INSERT INTO products (product_id, name, price, active) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, product.getProductId());
        ps.setString(2, product.getName());
        ps.setDouble(3, product.getPrice());
        ps.setString(4, String.valueOf(product.getActive()));
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void updateProduct(Product product) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "UPDATE products SET name = ?, price = ?, active = ? WHERE product_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setDouble(2, product.getPrice());
        ps.setString(3, String.valueOf(product.getActive()));
        ps.setInt(4, product.getProductId());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public void deleteProduct(int productId) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "DELETE FROM products WHERE product_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        
        ps.setInt(1, productId);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public Product getProduct(int productId) throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "SELECT product_id, name, price, active FROM products WHERE product_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, productId);
        ResultSet rs = ps.executeQuery();
        Product product = null;

        if (rs.next()) {
            product = new Product();
            product.setProductId(rs.getInt("product_id"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getDouble("price"));
            product.setActive(rs.getString("active").charAt(0));
        }

        rs.close();
        ps.close();
        conn.close();

        return product;
    }

    public List<Product> getAllProducts() throws SQLException {
        Connection conn = OracleConnector.getConnection();
        String sql = "SELECT product_id, name, price, active FROM products";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        List<Product> products = new ArrayList<>();

        while (rs.next()) {
            Product product = new Product();
            product.setProductId(rs.getInt("product_id"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getDouble("price"));
            product.setActive(rs.getString("active").charAt(0));
            products.add(product);
        }

        rs.close();
        st.close();
        conn.close();

        return products;
    }
}
