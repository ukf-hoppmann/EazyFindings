/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;

/**
 * @author hoppmann
 *
 */

@SuppressWarnings("unchecked")
public class GeneInfoDB {
	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	
	
	
	public GeneInfoDB() {
		configuration = new Configuration().configure("hibernate/hibernateGeneInfoDBSqlite.cfg.xml")
				.addAnnotatedClass(HGMD.class)
				.addAnnotatedClass(OMIM.class)
				.addAnnotatedClass(CCDS.class)
				.addAnnotatedClass(DbNSFP.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		sf = configuration.buildSessionFactory(registry);
	}




	
	
	
	
	public List<CCDS> getCCDSinfoByGene (String geneName) {
	
		Session session = sf.openSession();
        session.beginTransaction();

        Query<CCDS> q = session.createQuery("from CCDS where geneName = :geneName");
        q.setParameter("geneName", geneName);
        
        List<CCDS> ccdsResultLists = q.getResultList(); 

        session.close();
        
        return ccdsResultLists;
	}

	
	
	
	
	
	
	
	public List<HGMD> getHGMDInfoByGene (String geneName) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query<HGMD> q = session.createQuery("from HGMD where geneName = :geneName");
		q.setParameter("geneName", geneName);
		
		List<HGMD> hgmdResultList = q.getResultList();
		
		session.close();
		
		return hgmdResultList;
		
	}






	
	public List<DbNSFP> getdbNSFPInfoByGene (String geneName) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query<DbNSFP> q = session.createQuery("from DbNSFP where geneName = :geneName");
		q.setParameter("geneName", geneName);
		
		List<DbNSFP> dbNsfpResultList = q.getResultList();
		
		session.close();
		
		return dbNsfpResultList;
		
	}
	
	
	
	
	
	
	
	
	
	public List<OMIM> getOmimInfoByGene (String geneName) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		Query<OMIM> q = session.createQuery("from OMIM where geneName = :geneName");
		q.setParameter("geneName", geneName);
		
		List<OMIM> omimResultList = q.getResultList();
		
		session.close();
		
		return omimResultList;
	}






















}
