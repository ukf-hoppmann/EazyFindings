/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.databases.dataDB.config;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.query.Query;

import de.hoppmann.databases.dataDB.MariaDbConfigurations;

/**
 *
 * @author hoppmann
 */
public class ConfigDB extends MariaDbConfigurations {
    
	
	private User user = new User(); 
	
	
	
	// Programmstart: Session Factory aufmachen und Session beginnen
	// Ende: Session zumachen
	
	// Für Queries und Updates: via "getCurrentSession" Zugriff auf die Session gewähren
	
	// Transaktionen: Stelle Methoden beginTransaction und endTransaction bereit
	
	
	
	
	
	
	
	
	
	
	
	@SuppressWarnings("rawtypes")
	public void persistFileInPath() {
		
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastUsedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastUsedFilePath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		
		session.close();
		
	}
	
	
	


	@SuppressWarnings("rawtypes")
	public void persistFileOutPath () {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastSavedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastSavedFilePath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		
		session.close();
		
	}
	
	
	
	@SuppressWarnings("rawtypes")
	public void persistReportOutPath () {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastSavedReportPath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastSavedReportPath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		
		session.close();
	}
	
	
	
	@SuppressWarnings("rawtypes")
	public void persistBamPath(String bamPath) {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastUsedBamPath = :newPath where id = :id");
		q.setParameter("newPath", bamPath);
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		
		session.close();

	}

	
	
	
	
	
	public void removeUser(User user) {
		
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		session.remove(user);
		session.getTransaction().commit();
		session.close();
		
	}
	
	
	
	
	
	
	public void persist() {

		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		session.saveOrUpdate(user);

		session.getTransaction().commit();
		session.close();

	}
	
	
	
	
	
	






	public void getData(String userName) {
		
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        CriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<User> query = builder.createQuery(User.class);
        
        Root<User> root = query.from(User.class);
        query.select(root).where(builder.equal(root.get("userName"), userName));
        
        user = session.createQuery(query).getSingleResult();
        
        session.getTransaction().commit();
        session.close();
        
	}
	
	
	
	
	
	private List<User> getUserList() {
		
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<User> query = builder.createQuery(User.class);
		query.from(User.class);

		List<User> userList = session.createQuery(query).list();
		session.getTransaction().commit();
		session.close();

		return userList;
		
	}
	
	
	
	
	public List<String> getNameList () {
		
		List<String> nameList = new LinkedList<String>();
		for (User curUser : getUserList()) {
			nameList.add(curUser.getUserName());
		}
		
		return nameList;
		
	}






	
	
	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
    
    
}
