package com.vehicle.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.vehicle.dao.ServiceDAO;
import com.vehicle.model.VehicleService;

public class AddServiceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        VehicleService s = new VehicleService();
        s.setDate(req.getParameter("date"));
        s.setMileage(Integer.parseInt(req.getParameter("mileage")));
        s.setCost(Double.parseDouble(req.getParameter("cost")));
        s.setNotes(req.getParameter("notes"));

        ServiceDAO dao = new ServiceDAO();
        dao.addService(s);

        res.sendRedirect("listService");
    }
}
