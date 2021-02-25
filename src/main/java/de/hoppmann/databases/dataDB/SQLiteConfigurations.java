package de.hoppmann.databases.dataDB;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class SQLiteConfigurations {
	
	
	protected Configuration configuration;
	protected ServiceRegistry registry;
	protected SessionFactory sessionFactory;

	
	public SQLiteConfigurations() {
//	configuration = new Configuration().configure("hibernate/hibernateConfigDBMariaDB.cfg.xml")
//			configuration = new Configuration().configure("hibernate/hibernateConfigDBMySql.cfg.xml")
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
					.addAnnotatedClass(User.class)
					.addAnnotatedClass(FilterInfo.class)
					.addAnnotatedClass(PatientInfo.class)
					.addAnnotatedClass(RunInfo.class);
			registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
			sessionFactory = configuration.buildSessionFactory(registry);
	}
	

}
