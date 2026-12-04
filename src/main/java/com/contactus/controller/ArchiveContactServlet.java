
package com.contactus.controller;

import java.io.IOException;

import com.contactus.repository.ContactRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin/contactus/archive")
public class ArchiveContactServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ContactRepository contactRepository;

    @Override
    public void init() {
        contactRepository = new ContactRepository();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check admin authentication
        if (session == null ||
                !Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {

            response.sendRedirect(
                request.getContextPath() + "/admin/login"
            );
            return;
        }

        // Get contact request ID
        String idParameter = request.getParameter("id");

        try {

            int id = Integer.parseInt(idParameter);

            // Update request status to ARCHIVED
            boolean archived = contactRepository.archiveRequest(id);

            if (archived) {
                System.out.println("Contact request archived successfully!");
            } else {
                System.out.println("Unable to archive contact request.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid contact request ID.");
        }

        // Return to admin dashboard
        response.sendRedirect(
            request.getContextPath() + "/admin/contactus/requests"
        );
    }
}
