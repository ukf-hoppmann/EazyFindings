package de.hoppmann.databases.dataDB.variants;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variants.VariantId;

public class VariantsDB {

	
	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	
	
	public VariantsDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Variants.class)
				.addAnnotatedClass(Annotations.class)
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(FilterInfo.class);
				
		
		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
		
		sf = configuration.buildSessionFactory(registry);
	}

	
	
	public void persistVariant(Variants variant) {
		Session s = sf.openSession();
		s.beginTransaction();
		s.saveOrUpdate(variant.getVariantId().getAnnotations());
		s.saveOrUpdate(variant);
		s.getTransaction().commit();
		s.close();

	}
	
	
	
	
	
	public List<Variants> retrieveVariantsByPatient (PatientInfo patInfo, RunInfo runInfo){
		
		Session s = sf.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
		Root<Variants> root = query.from(Variants.class);
		
//		Predicate patPredicate = builder.equal(root.get("variantId").get("patientInfo"), patInfo);
//		Predicate runPredicate = builder.equal(root.get("variantId").get("runInfo"), runInfo);
//		query.select(root).where(builder.and(runPredicate));	
		query.select(root).where(
					builder.equal(root.get("variantId").get("patientInfo"), patInfo),
					builder.equal(root.get("variantId").get("runInfo"), runInfo)
				);
		
		List<Variants> varList = s.createQuery(query).getResultList();
		
		return varList;
	}
	
	
	
	
	
	
	
	public List<Variants> retrieveVariantByAnnotation (VariantId varId) {
		Session s = sf.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
		Root<Variants> root = query.from(Variants.class);
		
		query.select(root).where(builder.equal(root.get("variantId"), varId));
		
		List<Variants> varList = s.createQuery(query).getResultList();
		s.close();
		
		return varList;
	}
	
	
	
	
	
	public List<Variants> retrieveVariantByPosition (String chr, Integer start, Integer end, String ref, String alt) {
		Session s = sf.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
		Root<Variants> root = query.from(Variants.class);
		query.select(root).where(builder.equal(root.get("start"), start));
		
		List<Variants> varList = s.createQuery(query).getResultList();
		s.close();
		
		return varList;
	}
	
	
	
	
	
	
}
