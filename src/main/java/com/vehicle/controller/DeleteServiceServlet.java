package com.vehicle.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.vehicle.dao.ServiceDAO;

public class DeleteServiceServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Get the 'id' parameter from URL
            String idParam = request.getParameter("id");

            if (idParam != null && !idParam.isEmpty()) {
                int id = Integer.parseInt(idParam);

                // Create DAO object and delete record
                ServiceDAO dao = new ServiceDAO();
                dao.deleteService(id);
            }

            // Redirect back to list page
            response.sendRedirect("listService");

        } catch (Exception e) {
            e.printStackTrace();
            // Optional: Forward to an error page
            request.setAttribute("errorMessage", "Error deleting service record.");
            RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
            rd.forward(request, response);
        }
    }
}
