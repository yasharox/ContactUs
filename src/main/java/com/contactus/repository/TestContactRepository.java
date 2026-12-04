
package com.contactus.repository;

import com.contactus.model.ContactRequest;

public class TestContactRepository {

    public static void main(String[] args) {

        // Create a sample contact request
        ContactRequest request = new ContactRequest(
                "John Smith",
                "john@gmail.com",
                "I would like to know more about your services."
        );

        // Create repository object
        ContactRepository repository = new ContactRepository();

        // Save the request into PostgreSQL
        boolean result = repository.saveContactRequest(request);

        // Display result
        if (result) {
            System.out.println("Contact request saved successfully!");
        } else {
            System.out.println("Failed to save contact request!");
        }
    }
}
