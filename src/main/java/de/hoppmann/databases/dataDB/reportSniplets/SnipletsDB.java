package de.hoppmann.databases.dataDB.reportSniplets;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaDbConfigurations;

public class SnipletsDB extends MariaDbConfigurations {



	Session session = sessionFactory.openSession();



	public void persist(GeneSniplet sniplet) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		sniplet.setLastModified(dtf.format(localDate));

		session.beginTransaction();
		session.saveOrUpdate(sniplet);
		session.getTransaction().commit();


	}




	public void persist(PhenotypeSniplet sniplet) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		sniplet.setLastModified(dtf.format(localDate));

		session.beginTransaction();
		session.saveOrUpdate(sniplet);
		session.getTransaction().commit();
	}


	
	
	
	

	public List<GeneSniplet> getGeneList() {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<GeneSniplet> query = builder.createQuery(GeneSniplet.class);
		query.from(GeneSniplet.class);
		List<GeneSniplet> geneSnipletList = session.createQuery(query).getResultList();
		return geneSnipletList;
	}



	public List<String> getGeneNameList() {
		List<GeneSniplet> geneSnipletList = getGeneList();
		List<String> geneNameList = new LinkedList<String>();
		geneSnipletList.stream().forEach(data -> geneNameList.add(data.getGeneName()));
		return geneNameList;
	}



	
	public GeneSniplet getGeneSniplet(String geneName) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<GeneSniplet> query = builder.createQuery(GeneSniplet.class);
		Root<GeneSniplet> root = query.from(GeneSniplet.class);
		query.select(root).where(builder.equal(root.get("geneName"), geneName));
		GeneSniplet sniplet = session.createQuery(query).getSingleResult();
		return sniplet;
	}
	
	
	
	
	
	
	public List<PhenotypeSniplet> getPhenotypeList() {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PhenotypeSniplet> query = builder.createQuery(PhenotypeSniplet.class);
		query.from(PhenotypeSniplet.class);
		List<PhenotypeSniplet> phenotypeSnipletList = session.createQuery(query).getResultList();
		return phenotypeSnipletList;
	}


	public List<String> getPhenotypeNameList() {
		List<PhenotypeSniplet> phenoSnipletList = getPhenotypeList();
		List<String> phenoNameList = new LinkedList<String>();
		phenoSnipletList.stream().forEach(data -> phenoNameList.add(data.getPhenotypeName()));
		return phenoNameList;
	}


	public PhenotypeSniplet getPhenotypeSniplet(String phenotypeName) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PhenotypeSniplet> query = builder.createQuery(PhenotypeSniplet.class);
		Root<PhenotypeSniplet> root = query.from(PhenotypeSniplet.class);
		query.select(root).where(builder.equal(root.get("phenotypeName"), phenotypeName));
		PhenotypeSniplet sniplet = session.createQuery(query).getSingleResult();
		return sniplet;
	}
	
	
	
	
	

	public void removeSniplet (PhenotypeSniplet sniplet) {
		session.beginTransaction();
		session.delete(sniplet);
		session.getTransaction().commit();
	}





	public void removeSniplet (GeneSniplet sniplet) {
		session.beginTransaction();
		session.delete(sniplet);
		session.getTransaction().commit();
	}






}
