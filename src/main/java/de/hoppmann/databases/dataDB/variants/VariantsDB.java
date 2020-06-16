package de.hoppmann.databases.dataDB.variants;

import org.hibernate.Session;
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
				.addAnnotatedClass(Variants.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}
	
	
	
	public void persistVariants (Variants variants) {
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(variants);
		s.getTransaction().commit();
		s.close();	
	}
	
	
	
	
	
	
	

}
