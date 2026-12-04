
package com.contactus.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.contactus.model.ContactRequest;
import com.contactus.util.DBConnection;

public class ContactRepository {

    public boolean saveContactRequest(ContactRequest request) {

        String sql = "INSERT INTO contact_requests "
                   + "(full_name, email, message, status) "
                   + "VALUES (?, ?, ?, 'ACTIVE')";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection is null!");
                return false;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, request.getFullName());
                statement.setString(2, request.getEmail());
                statement.setString(3, request.getMessage());

                int rowsInserted = statement.executeUpdate();

                return rowsInserted > 0;
            }

        } catch (SQLException e) {

            System.out.println("Error saving contact request!");
            e.printStackTrace();

            return false;
        }
    }
}
