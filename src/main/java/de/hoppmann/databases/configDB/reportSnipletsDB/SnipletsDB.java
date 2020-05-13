package de.hoppmann.databases.configDB.reportSnipletsDB;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class SnipletsDB {

	
	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;


		
	public SnipletsDB() {
		
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(GeneSniplet.class)
				.addAnnotatedClass(PhenotypeSniplet.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}
	
	
	
	

	
	
	
	
	public List<String> getGeneNamesList() {
		
		List<String> geneNameList = new LinkedList<String>();
		
		for (GeneSniplet curGeneSniplet : getGeneSnipletsList()) {
			geneNameList.add(curGeneSniplet.getGeneName());
		}
		
		return geneNameList;
		
	}
	
	

	
	
	
	public List<String> getPhenotypeNameList (GeneSniplet geneSniplets) {
		
		List<String> phenotypeNameList = new LinkedList<String>();
		
		for (PhenotypeSniplet phenotypeSniplets : getPhenotypeSnipletList(geneSniplets)) {
			phenotypeNameList.add(phenotypeSniplets.getPhenotypeName());
		}
		
		return phenotypeNameList;
		
	}
	
	
	

	
	
	
	
	public List<PhenotypeSniplet> getPhenotypeSnipletList (GeneSniplet geneSniplets) {
		
		Session session = null;
		List<PhenotypeSniplet> diseaseSnipletsList = new LinkedList<PhenotypeSniplet>();
		
		try {
			
			session = sf.openSession();
			session.beginTransaction();
			
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<PhenotypeSniplet> query = builder.createQuery(PhenotypeSniplet.class);
			
			Root<PhenotypeSniplet> root = query.from(PhenotypeSniplet.class);
			
			query.select(root).where(builder.equal(root.get("geneSniplets"), geneSniplets));
			
			diseaseSnipletsList = session.createQuery(query).getResultList();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return diseaseSnipletsList;
		
	}
	
	
	
	
	
	
	
	
	
	public List<GeneSniplet> getGeneSnipletsList () {
		
		Session session = null;
		List<GeneSniplet> geneSnipletsList = new LinkedList<GeneSniplet>();
		
		try {
			
			session = sf.openSession();
			session.beginTransaction();
			
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<GeneSniplet> query = builder.createQuery(GeneSniplet.class);
			query.from(GeneSniplet.class);

			geneSnipletsList = session.createQuery(query).getResultList();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		
		
		return geneSnipletsList;
	}
	
	
	

	
	
	
	public void persist (GeneSniplet geneSniplets, PhenotypeSniplet diseaseSniplets) {
		Session session = null;
		try {
		
			session = sf.openSession();
			session.beginTransaction();
			session.saveOrUpdate(geneSniplets);
			session.saveOrUpdate(diseaseSniplets);
			session.getTransaction().commit();


		} finally {
			if (session != null) {
				session.close();
			}
		}
		
	}

	
	
	
}
