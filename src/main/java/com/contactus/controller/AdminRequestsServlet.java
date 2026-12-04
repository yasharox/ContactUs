
package com.contactus.controller;

import java.io.IOException;
import java.util.List;

import com.contactus.model.ContactRequest;
import com.contactus.repository.ContactRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/admin/contactus/requests")
public class AdminRequestsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ContactRepository contactRepository;

    @Override
    public void init() {
        contactRepository = new ContactRepository();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                !Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {

            response.sendRedirect(
                request.getContextPath() + "/admin/login"
            );
            return;
        }

        List<ContactRequest> activeRequests =
                contactRepository.getRequestsByStatus("ACTIVE");

        List<ContactRequest> archivedRequests =
                contactRepository.getRequestsByStatus("ARCHIVED");

        request.setAttribute("activeRequests", activeRequests);
        request.setAttribute("archivedRequests", archivedRequests);

        request.getRequestDispatcher("/admin/admin-requests.jsp")
               .forward(request, response);
    }
}
