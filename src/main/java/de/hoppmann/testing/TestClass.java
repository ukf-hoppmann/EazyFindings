package de.hoppmann.testing;

import java.io.File;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import de.hoppmann.databases.propertyFile.ConfigFile;

public class TestClass {

	
	public TestClass() {

		
		String JDBC_DRIVER = "org.mariadb.jdbc.Driver";
		String DB_URL = "jdbc:mariadb://localhost:3306/";
		String USER = "root";
		String PASS = "6enetiX";
		
		Connection con = null;
		
		try {
			Class.forName(JDBC_DRIVER);
			con = DriverManager.getConnection(DB_URL, USER, PASS);
			DatabaseMetaData metaData = con.getMetaData();
			Statement st = con.createStatement();
			String query = "SHOW DATABASES LIKE \'eazy%\'";
			ResultSet res = st.executeQuery(query);
			
			while (res.next()) {
				System.out.println(res.getString(1));
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
	
	}
	
	
	
	
	
	
	
	
	
}
