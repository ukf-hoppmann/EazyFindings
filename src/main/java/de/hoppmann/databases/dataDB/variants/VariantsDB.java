package de.hoppmann.databases.dataDB.variants;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class VariantsDB {

	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	public VariantsDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Variants.class)
				.addAnnotatedClass(Annotations.class)
				.addAnnotatedClass(PatientAnnotations.class);
				
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}

	
	
	
	
	public void addVariant() {
		
	}
	
	
	public void updateAnnotation() {
		
	}

	
	
	public void deleteVariant() {
		
	}
	
	
	
	
	
}
