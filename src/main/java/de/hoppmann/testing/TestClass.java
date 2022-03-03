package de.hoppmann.testing;

import java.util.LinkedList;
import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.VariantDB;

public class TestClass {

	
	public TestClass() {

		
		
//		System.out.println(Screen.getScreens());
//		System.out.println(Screen.getPrimary());
//		System.out.println(Screen.getScreens().contains(Screen.getPrimary()));

		
		
		String gene = "HPS1%";
		List<String> geneList = new LinkedList<>();
		geneList.add(gene);
		VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
		
		System.out.println(varDB.getPatientByGeneList(geneList));
		
		
		
		
		
		
//		String JDBC_DRIVER = "org.mariadb.jdbc.Driver";
//		String DB_URL = "jdbc:mariadb://localhost:3306/";
//		String USER = "root";
//		String PASS = "6enetiX";
//		
//		Connection con = null;
//		
//		try {
//			Class.forName(JDBC_DRIVER);
//			con = DriverManager.getConnection(DB_URL, USER, PASS);
//			DatabaseMetaData metaData = con.getMetaData();
//			Statement st = con.createStatement();
//			String query = "SHOW DATABASES LIKE \'eazy%\'";
//			ResultSet res = st.executeQuery(query);
//			
//			while (res.next()) {
//				System.out.println(res.getString(1));
//			}
//			
//		} catch (ClassNotFoundException | SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		
		
		
		
	
	}
	
	
	
	
	
	
	
	
	
}

