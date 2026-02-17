package com.utility;


import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtility {
	private static DBUtility instance;
	private String dbname;

	private DBUtility() {
	}

	public static DBUtility getInstance() {
		if (instance == null)
			instance = new DBUtility();

		return instance;
	}

	public Connection getDBConnection() {
		String url = "";
		String user = "";
		String password = "";
		Connection con = null;
		if (this.dbname.equals("mysql")) {

			try {
				Properties properties = new Properties();
				FileInputStream input = new FileInputStream("resources/db1.properties");
				properties.load(input);
				String driver = properties.getProperty("driver");

				url = properties.getProperty("url");
				user = properties.getProperty("username");
				password = properties.getProperty("password");

				con = DriverManager.getConnection(url, user, password);
			} catch (SQLException | IOException e) {
				System.out.println("DATABASE CONNECTION ISSUES  mysql 1");
			}

		} else if (dbname.equals("postgres")) {
			try {
				Properties properties = new Properties();
				FileInputStream input = new FileInputStream("resources/db2.properties");
				properties.load(input);
				String driver = properties.getProperty("driver");

				url = properties.getProperty("url");
				user = properties.getProperty("username");
				password = properties.getProperty("password");
				con = DriverManager.getConnection(url, user, password);
			} catch (SQLException | IOException e) {
				System.out.println("DATABASE CONNECTION ISSUES  postgres 1");
			}

		} else {
			throw new RuntimeException("Excption While Switch DB ");
		}

		return con;
	}

	public Connection getDBConnection(String dbname) {
		String url = "";
		String user = "";
		String password = "";

		Connection con = null;

		this.dbname = dbname;
		if (dbname.equals("mysql")) {

			try {
				Properties properties = new Properties();
				FileInputStream input = new FileInputStream("resources/db1.properties");
				properties.load(input);
				String driver = properties.getProperty("driver");

				url = properties.getProperty("url");
				user = properties.getProperty("username");
				password = properties.getProperty("password");

				con = DriverManager.getConnection(url, user, password);
			} catch (SQLException | IOException e) {
				System.out.println("DATABASE CONNECTION ISSUES  mysql 2");
			}

		} else if (dbname.equals("postgres")) {
			try {
				Properties properties = new Properties();
				FileInputStream input = new FileInputStream("resources/db2.properties");
				properties.load(input);
				String driver = properties.getProperty("driver");
				url = properties.getProperty("url");
				user = properties.getProperty("username");
				password = properties.getProperty("password");
				con = DriverManager.getConnection(url, user, password);

			} catch (SQLException | IOException e) {
				System.out.println("DATABASE CONNECTION ISSUES  posgres 2");
			}

		} else {
			throw new RuntimeException("Excption While Switch DB ");
		}

		return con;
	}

}




