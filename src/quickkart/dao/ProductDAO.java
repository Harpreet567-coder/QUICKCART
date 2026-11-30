
package quickkart.dao;

import quickkart.db.DatabaseConnection;
import quickkart.model.Product;
import java.sql.*;
import java.util.*;

public class ProductDAO {

    // Fetch all products from the database
    public List<Product> findAll() throws SQLException {
        List<Product> list = new ArrayList<Product>();

        String sql = "SELECT product_id, name, category, price "
                   + "FROM products ORDER BY name";

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            ResultSet r = p.executeQuery()
        ) {
            while (r.next()) {
                list.add(
                    new Product(
                        r.getInt(1),
                        r.getString(2),
                        r.getString(3),
                        r.getDouble(4)
                    )
                );
            }
        }

        return list;
    }

    // Add a new product to the database
    public void add(Product product) throws SQLException {
        String sql = "INSERT INTO products(name, category, price) "
                   + "VALUES(?,?,?)";

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(sql)
        ) {
            p.setString(1, product.getName());
            p.setString(2, product.getCategory());
            p.setDouble(3, product.getPrice());

            p.executeUpdate();
        }
    }
}
