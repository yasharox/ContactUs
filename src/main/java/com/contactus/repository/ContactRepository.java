
package com.contactus.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.contactus.model.ContactRequest;
import com.contactus.util.DBConnection;

public class ContactRepository {

    // Save contact request
    public boolean saveContactRequest(ContactRequest request) {

        String sql = "INSERT INTO contact_requests "
                   + "(full_name, email, message, status) "
                   + "VALUES (?, ?, ?, 'ACTIVE')";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, request.getFullName());
                statement.setString(2, request.getEmail());
                statement.setString(3, request.getMessage());

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get contact requests by status
    public List<ContactRequest> getRequestsByStatus(String status) {

        List<ContactRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM contact_requests "
                   + "WHERE status = ? ORDER BY created_at DESC";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return requests;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, status);

                try (ResultSet resultSet = statement.executeQuery()) {

                    while (resultSet.next()) {

                        ContactRequest request = new ContactRequest();

                        request.setId(resultSet.getInt("id"));
                        request.setFullName(resultSet.getString("full_name"));
                        request.setEmail(resultSet.getString("email"));
                        request.setMessage(resultSet.getString("message"));
                        request.setStatus(resultSet.getString("status"));
                        request.setCreatedAt(
                            resultSet.getTimestamp("created_at")
                        );

                        requests.add(request);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return requests;
    }

    // Archive a contact request
    public boolean archiveRequest(int id) {

        String sql = "UPDATE contact_requests "
                   + "SET status = 'ARCHIVED' WHERE id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
