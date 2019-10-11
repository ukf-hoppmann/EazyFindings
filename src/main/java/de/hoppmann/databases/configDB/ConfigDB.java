/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.databases.configDB;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 *
 * @author hoppmann
 */
public class ConfigDB {
    
    

	public void setData () {
		
		User configData = new User();
//		configData.setIdCol(0);C
		configData.setGeneCol("gene");
		configData.setUserNameCol("Anselm");
		
		
		
		Configuration con = new Configuration().configure("hibernate/configDB/hibernate.cfg.xml").addAnnotatedClass(User.class);
		SessionFactory sf = con.buildSessionFactory();
		Session session = sf.openSession();
		
		Transaction tx = session.beginTransaction();
		
		session.save(configData);
		
		tx.commit();
		
		
	}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
