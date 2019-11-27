/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.databases.configDB.config;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;

/**
 *
 * @author hoppmann
 */
public class ConfigDB {
    
	
	private static ConfigDB instance;
	
	
	private User user = new User(); 
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	
	// Programmstart: Session Factory aufmachen und Session beginnen
	// Ende: Session zumachen
	
	// Für Queries und Updates: via "getCurrentSession" Zugriff auf die Session gewähren
	
	// Transaktionen: Stelle Methoden beginTransaction und endTransaction bereit
	
	
	
	public static synchronized ConfigDB getInstance() {
		
		if (ConfigDB.instance == null) {
			ConfigDB.instance = new ConfigDB();
		}
		return ConfigDB.instance;
	}
	
	
	
	
	
	
	private ConfigDB() {
		
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(User.class);
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		sf = configuration.buildSessionFactory(registry);
		
	}
	
	
	
	
	
	
	
	
	
	
	public void persistFileInPath() {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastUsedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastUsedFilePath());
		q.setParameter("id", user.getId());
		q.executeUpdate();
		
		session.close();
		
	}
	
	
	


	public void persistFileOutPath () {
		
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastSavedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastSavedFilePath());
		q.setParameter("id", user.getId());
		q.executeUpdate();
		
		session.close();
		
	}
	
	
	
	
	
	
	
	
	public void removeUser(long id) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("delete User where id = :id");
		q.setParameter("id", id);
		q.executeUpdate();
		session.close();
		
	}
	
	
	
	
	
	
	public void saveData() {

		Session session = sf.openSession();
		session.beginTransaction();
		
		session.saveOrUpdate(user);

		session.getTransaction().commit();
		session.close();

	}
	
	
	
	
	
	






	public void getData(String userName) {
		
        Session session = sf.openSession();
        session.beginTransaction();

        Query q = session.createQuery("from User where userName = :name");
        q.setParameter("name", userName);
        
        
        user = (User) q.uniqueResult();

        session.getTransaction().commit();
        session.close();
        
	}
	
	
	
	
	
	
	
	
	public List<String> getNameList () {
		
		Session session = sf.openSession();
		
		session.beginTransaction();
		
		Query q = session.createQuery("select userName from User");
		
		List<String> nameList = (List<String>) q.getResultList();
		
		session.getTransaction().commit();
		session.close();
		
		return nameList;
		
	}






	
	
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	
	
	
	
	
	
	
	
	
	

    
    
    
    
    
    
    
    
    
    
    
}
