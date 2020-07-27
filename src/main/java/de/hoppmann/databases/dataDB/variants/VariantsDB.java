package de.hoppmann.databases.dataDB.variants;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class VariantsDB {

	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	public VariantsDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Variants.class)
				.addAnnotatedClass(Annotations.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(FilterInfo.class);
				
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}

	
	
	
	
	public void persistVariant(Variants variant) {
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(variant);
		s.getTransaction().commit();
		s.close();
	}
	
	
	public void updateAnnotation() {
		
	}

	
	
	public void deleteVariant() {
		
	}
	
	
	
	
	
}
