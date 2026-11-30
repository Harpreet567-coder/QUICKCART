package quickkart.dao;

import quickkart.db.DatabaseConnection;
import quickkart.model.*;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    public List<Picker> findPickers() throws SQLException {
        List<Picker> list = new ArrayList<Picker>();

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "SELECT employee_id, name, phone, salary FROM employees WHERE role='PICKER'"
            );
            ResultSet r = p.executeQuery()
        ) {
            while (r.next()) {
                list.add(
                    new Picker(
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

    public List<DeliveryPartner> findPartners() throws SQLException {
        List<DeliveryPartner> list = new ArrayList<DeliveryPartner>();

        try (
            Connection c = DatabaseConnection.getConnection();
            PreparedStatement p = c.prepareStatement(
                "SELECT employee_id, name, phone, salary FROM employees WHERE role='DELIVERY'"
            );
            ResultSet r = p.executeQuery()
        ) {
            while (r.next()) {
                list.add(
                    new DeliveryPartner(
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
}