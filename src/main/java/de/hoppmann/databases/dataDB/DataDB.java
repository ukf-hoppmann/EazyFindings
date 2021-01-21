package de.hoppmann.databases.dataDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.databases.dataDB.panels.Disease;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.dataDB.reportSniplets.GeneSniplet;
import de.hoppmann.databases.dataDB.reportSniplets.PhenotypeSniplet;
import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.AnnotationNotes;
import de.hoppmann.databases.dataDB.variants.PatRunData;
import de.hoppmann.databases.dataDB.variants.Variant;

public class DataDB {

	
	protected Configuration configuration;
	protected ServiceRegistry registry;
	protected SessionFactory sessionFactory;
	
	protected Connection con;
	private String host = "127.0.0.1";
	private String port = "3307";
	private String database = "eazyData";
	private String username = "root";
	private String password = "root";
	
	
	
	public DataDB() {
		
		
		

//		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
//		configuration = new Configuration().configure("hibernate/hibernateConfigDBMariaDB.cfg.xml")
//		try {
////			con = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/" + database + 
////					"?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=system&createDatabaseIfNotExist=true", username, password);
//			con = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/" + database + 
//					"?useUnicode=true&serverTimezone=system&createDatabaseIfNotExist=true", username, password);
//
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		configuration = new Configuration().configure("hibernate/hibernateConfigDBMariaDB.cfg.xml")
//		configuration = new Configuration().configure("hibernate/hibernateConfigDBMySql.cfg.xml")
				.addAnnotatedClass(User.class)
				.addAnnotatedClass(Disease.class)
				.addAnnotatedClass(Panel.class)
				.addAnnotatedClass(GeneSniplet.class)
				.addAnnotatedClass(PhenotypeSniplet.class)
				.addAnnotatedClass(Variant.class)
				.addAnnotatedClass(Annotation.class)
				.addAnnotatedClass(AnnotationNotes.class)
				.addAnnotatedClass(PatRunData.class)
				.addAnnotatedClass(FilterInfo.class)
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class);
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		sessionFactory = configuration.buildSessionFactory(registry);
		
	}
	
	
	
	
}
