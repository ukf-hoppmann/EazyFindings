package de.hoppmann.databases.configDB.reportSnipletsDB;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class SnipletsDB {

	
	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;


		
	public SnipletsDB() {
		
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(GeneSniplets.class)
				.addAnnotatedClass(DiseaseSniplets.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}
	
	
	
	
	public List<String> getGeneNames () {
		
		
		return null;
	}
	
	
	
	private void storeLastModified (DiseaseSniplets diseaseSniplets) {
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		
		diseaseSniplets.setLastUpdate(dtf.format(localDate));
		
	}

	
	
	
	public void persist (GeneSniplets geneSniplets, DiseaseSniplets diseaseSniplets) {

		storeLastModified(diseaseSniplets);
		
		Session session = sf.openSession();
		session.beginTransaction();
		session.saveOrUpdate(geneSniplets);
		session.saveOrUpdate(diseaseSniplets);
		session.getTransaction().commit();
		session.close();

	}

	
	
	
}
