package de.hoppmann.databases.dataDB.variants;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class VariantsDB {

	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	public VariantsDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Variants.class)
				.addAnnotatedClass(Annotations.class)
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(FilterInfo.class);
				
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}

	
	
	
	
//	public void persistAnnotation (Annotations annotation) {
//		Session s = sf.openSession();
//		s.beginTransaction();
//		s.saveOrUpdate(annotation);
//		s.getTransaction().commit();
//		s.close();
//	}
	
	
	
	public void persistVariant(Variants variant) {
		
		System.out.println("CHECK IF ANNOTATION EXISTS OR NOT THEN SAVE CORRESPONDINGLY");
	}
	
	
	
	private void persistVariantAndAnnotation (Variants variant) {
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(variant.getAnnotations());
		s.saveOrUpdate(variant);
		s.getTransaction().commit();
		s.close();

	}
	
	
	private void persistVariantOnly (Variants variant) {
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(variant.getAnnotations());
		s.saveOrUpdate(variant);
		s.getTransaction().commit();
		s.close();
	}
	
	
	public Annotations retrieveAnnotation (Variants var) {
		return null;
	}
	
	
	
	
	public void updateAnnotation() {
		
	}

	
	
	public void deleteVariant() {
		
	}
	
	
	
	
	
}
