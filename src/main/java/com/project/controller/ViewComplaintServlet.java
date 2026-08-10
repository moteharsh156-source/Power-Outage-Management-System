package com.project.controller;

import java.io.IOException;

import java.util.List;

import com.project.dao.ComplaintDAO;
import com.project.model.Complaints;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewComplaintServlet")
public class ViewComplaintServlet extends HttpServlet{
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException,IOException{
        
    	try{
            ComplaintDAO Cdao = new ComplaintDAO();
            List<Complaints> complaints = Cdao.getAllComplaints();
            req.setAttribute("complaints", complaints);
            req.getRequestDispatcher("viewComplaints.jsp").forward(req, resp);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}