package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		String driver="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/ems";
		String username="root";
		String password="root";
		//loading the driver
		Class.forName(driver);
		//establishing the connection
		Connection connection=DriverManager.getConnection(url, username, password);
		connection.setAutoCommit(false);
		return connection;
	}

}
