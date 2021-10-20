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

import org.hibernate.query.Query;

import de.hoppmann.databases.MariaDbConfigurations;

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
		session.beginTransaction();
		
		Query q = session.createQuery("update User set lastUsedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastUsedFilePath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		session.getTransaction().commit();
	}
	
	
	


	@SuppressWarnings("rawtypes")
	public void persistFileOutPath () {
		session.beginTransaction();
		Query q = session.createQuery("update User set lastSavedFilePath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastSavedFilePath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		session.getTransaction().commit();
	}
	
	
	
	@SuppressWarnings("rawtypes")
	public void persistReportOutPath () {
		session.beginTransaction();
		Query q = session.createQuery("update User set lastSavedReportPath = :newPath where id = :id");
		q.setParameter("newPath", user.getLastSavedReportPath());
		q.setParameter("id", user.getUserId());
		q.executeUpdate();
		session.getTransaction().commit();
	}
	
	
	
	public void removeUser(User user) {
		session.beginTransaction();
		session.remove(user);
		session.getTransaction().commit();
	}
	
	
	
	
	
	
	public void persist() {
		session.beginTransaction();
		session.saveOrUpdate(user);
		session.getTransaction().commit();
	}
	
	
	
	
	
	






	public void loadUserByName(String userName) {
		
        session.beginTransaction();
        CriteriaBuilder builder = session.getCriteriaBuilder();
        CriteriaQuery<User> query = builder.createQuery(User.class);
        Root<User> root = query.from(User.class);
        query.select(root).where(builder.equal(root.get("userName"), userName));
        user = session.createQuery(query).getSingleResult();
        session.getTransaction().commit();
        
	}
	
	
	
	
	
	private List<User> getUserList() {
		
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<User> query = builder.createQuery(User.class);
		query.from(User.class);
		List<User> userList = session.createQuery(query).list();
		session.getTransaction().commit();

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
