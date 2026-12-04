package com.contactus.controller;

import java.io.IOException;

import com.contactus.model.ContactRequest;
import com.contactus.repository.ContactRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/contactus")
public class ContactUsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ContactRepository contactRepository;

    @Override
    public void init() throws ServletException {
        contactRepository = new ContactRepository();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/contactus.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        // Basic validation
        if (fullName == null || fullName.isBlank()
                || email == null || email.isBlank()
                || message == null || message.isBlank()) {

            request.setAttribute("errorMessage",
                    "All fields are required.");

            request.getRequestDispatcher("/contactus.jsp")
                   .forward(request, response);

            return;
        }

        // Create model object
        ContactRequest contactRequest =
                new ContactRequest(fullName, email, message);

        // Save using repository
        boolean saved =
                contactRepository.saveContactRequest(contactRequest);

        if (saved) {

            request.setAttribute("successMessage",
                    "Your message has been submitted successfully!");

        } else {

            request.setAttribute("errorMessage",
                    "Unable to submit your message. Please try again.");
        }

        request.getRequestDispatcher("/contactus.jsp")
               .forward(request, response);
    }
}
