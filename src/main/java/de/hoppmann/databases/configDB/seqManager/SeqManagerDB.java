package de.hoppmann.databases.configDB.seqManager;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class SeqManagerDB {
	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	public SeqManagerDB () {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(FilterInfo.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}

	
	
	
	public void persist (PatientInfo patInfo) {
		
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(patInfo);
		s.getTransaction().commit();
		s.close();
		
	}
	
	
	public void persist (PatientInfo patInfo, RunInfo runInfo) {
		
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(runInfo);
		s.saveOrUpdate(patInfo);
		s.getTransaction().commit();;
		s.close();
		
	}
	
	
	
	public void persist (PatientInfo patInfo, RunInfo runInfo, FilterInfo filterInfo) {
		filterInfo.setRunInfo(runInfo);
		runInfo.setPatientInfo(patInfo);
		Session s = sf.openSession();
		s.beginTransaction();
//		s.saveOrUpdate(patInfo);
//		s.saveOrUpdate(runInfo);
		s.saveOrUpdate(filterInfo);
		s.getTransaction().commit();
		s.close();
		
	}
	
	
	
	
	
}
