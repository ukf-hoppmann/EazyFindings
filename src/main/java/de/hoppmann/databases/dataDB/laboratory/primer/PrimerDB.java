package de.hoppmann.databases.dataDB.laboratory.primer;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaDbConfigurations;

/**
 * @author hoppmann
 *
 *This class handles all operations related to database querys
 *for the primer database table
 */

public class PrimerDB extends MariaDbConfigurations {

	private Session session;
	
	public PrimerDB(Session session) {
		super();
		this.session = session;
	}
	
	
	
	
	public void persist (PrimerAnnotation primAnno) {
		session.beginTransaction();
		session.saveOrUpdate(primAnno);
		session.getTransaction().commit();
	}
	
	public void persist (PrimerGene primerGene, PrimerAnnotation primerAnnotation) {
		primerAnnotation.setPrimerGene(primerGene);
		session.beginTransaction();
		session.saveOrUpdate(primerGene);
		session.saveOrUpdate(primerAnnotation);
		session.getTransaction().commit();
	}
	

	
	public List<PrimerAnnotation> getExpiredPrimer() {
		LocalDate expiredDate = LocalDate.now().minusYears(9).minusMonths(11);
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PrimerAnnotation> query = builder.createQuery(PrimerAnnotation.class);
		Root<PrimerAnnotation> root = query.from(PrimerAnnotation.class);
		Predicate entryDate = builder.lessThan(root.get("entryDate"), expiredDate);
		Predicate dissmissed = builder.not(root.get("dismissed"));
		query.select(root).where(builder.and(entryDate, dissmissed));
		try {
			return session.createQuery(query).getResultList();
		} catch (Exception e) {
			return new LinkedList<>();
		}
		
		
	}
	
	
	public PrimerGene getPrimerGeneByGeneName(String geneName) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PrimerGene> query = builder.createQuery(PrimerGene.class);
		Root<PrimerGene> root = query.from(PrimerGene.class);
		query.select(root).where(builder.equal(root.get("geneName"), geneName));
		try {
			return session.createQuery(query).getSingleResult();	
		} catch (Exception e) {
			return null;
		}
		
	}
	
	
	public List<PrimerAnnotation> getPrimerAnnotationByPrimerGene (PrimerGene gene) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PrimerAnnotation> query = builder.createQuery(PrimerAnnotation.class);
		Root<PrimerAnnotation> root = query.from(PrimerAnnotation.class);
		query.select(root).where(builder.equal(root.get("primerGene"), gene));
		return session.createQuery(query).getResultList();
	}
	
	
	
	public List<PrimerAnnotation> getPrimerAnnotationByGeneName (String geneName) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PrimerAnnotation> query = builder.createQuery(PrimerAnnotation.class);
		Root<PrimerAnnotation> root = query.from(PrimerAnnotation.class);
		query.select(root).where(builder.equal(root.get("primerGene").get("geneName"), geneName));
		try {
		return session.createQuery(query).getResultList();
		} catch (Exception e) {
			return new LinkedList<>();
		}
	}
	
	
	public List<String> getGeneNameList () {
		List<String> geneNameList = new LinkedList<>();
		getPrimerGeneList().stream().forEach(data -> geneNameList.add(data.getGeneName()));
		return geneNameList;
	}
	
	
	public List<PrimerGene> getPrimerGeneList () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PrimerGene> query = builder.createQuery(PrimerGene.class);
		Root<PrimerGene> root = query.from(PrimerGene.class);
		query.select(root);
		return session.createQuery(query).getResultList();
	}
	
	
}
