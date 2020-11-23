package de.hoppmann.databases.dataDB.reportSniplets;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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






	public void persist(GeneSniplet sniplet) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		sniplet.setLastModified(dtf.format(localDate));

		Session session = sf.openSession();
		session.beginTransaction();
		session.saveOrUpdate(sniplet);
		session.getTransaction().commit();
		session.close();


	}




	public void persist(PhenotypeSniplet sniplet) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		sniplet.setLastModified(dtf.format(localDate));

		Session session = sf.openSession();
		session.beginTransaction();
		session.saveOrUpdate(sniplet);
		session.getTransaction().commit();
		session.close();
	}


	
	
	
	

	public List<GeneSniplet> getGeneList() {
		Session session = sf.openSession();
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<GeneSniplet> query = builder.createQuery(GeneSniplet.class);
		query.from(GeneSniplet.class);
		List<GeneSniplet> geneSnipletList = session.createQuery(query).getResultList();
		session.close();
		return geneSnipletList;
	}



	public List<String> getGeneNameList() {
		List<GeneSniplet> geneSnipletList = getGeneList();
		List<String> geneNameList = new LinkedList<String>();
		geneSnipletList.stream().forEach(data -> geneNameList.add(data.getGeneName()));
		return geneNameList;
	}



	
	public GeneSniplet getGeneSniplet(String geneName) {
		Session session = sf.openSession();
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<GeneSniplet> query = builder.createQuery(GeneSniplet.class);
		Root<GeneSniplet> root = query.from(GeneSniplet.class);
		query.select(root).where(builder.equal(root.get("geneName"), geneName));
		GeneSniplet sniplet = session.createQuery(query).getSingleResult();
		session.close();
		return sniplet;
	}
	
	
	
	
	
	
	public List<PhenotypeSniplet> getPhenotypeList() {
		Session session = sf.openSession();
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PhenotypeSniplet> query = builder.createQuery(PhenotypeSniplet.class);
		query.from(PhenotypeSniplet.class);
		List<PhenotypeSniplet> phenotypeSnipletList = session.createQuery(query).getResultList();
		session.close();
		return phenotypeSnipletList;
	}


	public List<String> getPhenotypeNameList() {
		List<PhenotypeSniplet> phenoSnipletList = getPhenotypeList();
		List<String> phenoNameList = new LinkedList<String>();
		phenoSnipletList.stream().forEach(data -> phenoNameList.add(data.getPhenotypeName()));
		return phenoNameList;
	}


	public PhenotypeSniplet getPhenotypeSniplet(String phenotypeName) {
		Session session = sf.openSession();
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PhenotypeSniplet> query = builder.createQuery(PhenotypeSniplet.class);
		Root<PhenotypeSniplet> root = query.from(PhenotypeSniplet.class);
		query.select(root).where(builder.equal(root.get("phenotypeName"), phenotypeName));
		PhenotypeSniplet sniplet = session.createQuery(query).getSingleResult();
		session.close();
		return sniplet;
	}
	
	
	
	
	

	public void removeSniplet (PhenotypeSniplet sniplet) {
		Session session = null;
		try {
			session = sf.openSession();
			session.beginTransaction();
			session.delete(sniplet);
			session.getTransaction().commit();
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}





	public void removeSniplet (GeneSniplet sniplet) {
		Session session = null;
		try {
			session = sf.openSession();
			session.beginTransaction();
			session.delete(sniplet);
			session.getTransaction().commit();
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}






}
