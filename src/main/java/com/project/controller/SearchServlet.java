package com.project.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.project.dao.ComplaintDAO;
import com.project.model.Complaints;


@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		
		String complaint_id = req.getParameter("complaint_id");
		String location = req.getParameter("location");
		
		ComplaintDAO dao = new ComplaintDAO();
		
		List<Complaints> list;
		try {
			list = dao.searchcomplaints(complaint_id, location);
			req.setAttribute("complaints", list);
			
			RequestDispatcher rd = req.getRequestDispatcher("searchcomplaints.jsp");
	        rd.forward(req, resp);
			
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			resp.sendRedirect("techniciandashboard.jsp?page=home");
		}
		

}
}
