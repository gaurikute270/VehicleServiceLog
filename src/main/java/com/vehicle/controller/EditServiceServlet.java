package com.vehicle.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.vehicle.dao.ServiceDAO;
import com.vehicle.model.VehicleService;

public class EditServiceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));

            ServiceDAO dao = new ServiceDAO();
            VehicleService service = dao.getServiceById(id);

            if (service != null) {
                request.setAttribute("service", service);
                RequestDispatcher rd = request.getRequestDispatcher("editService.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Service record not found!");
                RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
                rd.forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error loading service details.");
            RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
            rd.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            VehicleService s = new VehicleService();
            s.setId(Integer.parseInt(request.getParameter("id")));
            s.setDate(request.getParameter("date"));
            s.setMileage(Integer.parseInt(request.getParameter("mileage")));
            s.setCost(Double.parseDouble(request.getParameter("cost")));
            s.setNotes(request.getParameter("notes"));

            ServiceDAO dao = new ServiceDAO();
            dao.updateService(s);

            response.sendRedirect("listService");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error updating service record.");
            RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
            rd.forward(request, response);
        }
    }
}
