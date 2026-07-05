package com.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;


public class DatabaseConnectionListener  implements ServletContextListener{

	PreparedStatement ps;
	ResultSet resultSet;
	Connection connection;
	
	@Override
	public void contextInitialized(ServletContextEvent event) {
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Load Success!!!");
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pharma", "root", "");
			System.out.println("Authentication Success!!!");
			
			ServletContext servletContext = event.getServletContext(); 
			servletContext.setAttribute("myConnection", connection);
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent arg0) {
		// TODO Auto-generated method stub
		
	}
}
	 
