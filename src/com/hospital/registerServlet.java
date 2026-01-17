package com.hospital;
import java.sql.*;
import java.io.IOException;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/registerServlet")
public class registerServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String dob = req.getParameter("dob");
		String phone = req.getParameter("phone");
		String address = req.getParameter("address");
		
		try {
			
			Connection connection = DBConnection.getConnection();
			
			PreparedStatement ps =  connection.prepareStatement("INSERT INTO patient(name, dob,phone, address) values(?,?,?,?)");
			ps.setString(1, name);
			ps.setString(2, dob);
			ps.setString(3, phone);
			ps.setString(4, address);
			
			int i = ps.executeUpdate();
			
			if (i > 0) {
				
				resp.sendRedirect("login.jsp");
			}else {
				resp.sendRedirect("register.jsp");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
