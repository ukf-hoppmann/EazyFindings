package de.hoppmann.databases.configDB.reportSniplets;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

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
				.addAnnotatedClass(GeneSniplets.class);
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}
	
	
	
	
	
	
	private void storeLastModified (GeneSniplets gs) {
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		
		gs.setLastModified(dtf.format(localDate));
	}


	
	public void removeSniplet (GeneSniplets gs) {
		Session session = null;
		try {
			session = sf.openSession();
			session.beginTransaction();
			session.delete(gs);
			session.getTransaction().commit();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		
	}
	
	
	
	
	
	public Set<String> getGeneNameSet () {
		
		Set<String> geneNameList = new HashSet<String>();
		List<GeneSniplets> geneSnipletList = new LinkedList<GeneSniplets>();
		Session session = null;

		try {
			session = sf.openSession();
			session.beginTransaction();
			
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<GeneSniplets> query = builder.createQuery(GeneSniplets.class);
			
			query.from(GeneSniplets.class);
			
			geneSnipletList = session.createQuery(query).list();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		for (GeneSniplets gs : geneSnipletList) {
			geneNameList.add(gs.getId().getGeneName());
		}
		
		return geneNameList;
		
	}
	
	
	
	
	
	public Set<String> getPhenotypeSetByGene (String geneName) {
		
		Set<String> phenoSet = new HashSet<String>();
		List<GeneSniplets> geneSnipletList = new LinkedList<>();
		Session session = null;
		
		try {
			session = sf.openSession();
			session.beginTransaction();
			
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<GeneSniplets> query = builder.createQuery(GeneSniplets.class);
			
			Root<GeneSniplets> root = query.from(GeneSniplets.class);
			query.select(root).where(builder.equal(root.get("id").get("geneName"), geneName));
			
			geneSnipletList = session.createQuery(query).getResultList();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		for (GeneSniplets gs : geneSnipletList) {
			phenoSet.add(gs.getId().getPhenotypeName());
		}
		
		
		return phenoSet;
	}

	
	
	
	public String getSnipletText (SnipletId id) {
		return getSniplet(id).getSniplet();
	}
	
	
	
	
	public GeneSniplets getSniplet (SnipletId id) {
		
		Session session = null;
		GeneSniplets geneSnipletsList;
		
		try {
			
			session = sf.openSession();
			session.beginTransaction();
			
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<GeneSniplets> query = builder.createQuery(GeneSniplets.class);
			Root<GeneSniplets> root = query.from(GeneSniplets.class);
			query.select(root).where(builder.equal(root.get("id"), id));
			
			geneSnipletsList = session.createQuery(query).getSingleResult();
			
		} finally {
			if (session != null) {
				session.close();
			}
		}
		
		
		
		return geneSnipletsList;
	}
	
	
	
	public void persist (GeneSniplets geneSniplets) {
		Session session = null;
		storeLastModified(geneSniplets);
		try {
		
			session = sf.openSession();
			session.beginTransaction();
			session.saveOrUpdate(geneSniplets);
			session.getTransaction().commit();
			session.close();

		} finally {
			if (session != null) {
				session.close();
			}
		}
		
	}

	
	
	
}
