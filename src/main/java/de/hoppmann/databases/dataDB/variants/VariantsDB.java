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
import org.hibernate.criterion.Restrictions;
import org.hibernate.service.ServiceRegistry;

import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import javafx.scene.transform.Rotate;

public class VariantsDB {


	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
	private Session session;


	public VariantsDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Variant.class)
				.addAnnotatedClass(Annotation.class)
				.addAnnotatedClass(PatientInfo.class)
				.addAnnotatedClass(RunInfo.class)
				.addAnnotatedClass(FilterInfo.class);


		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();

		sf = configuration.buildSessionFactory(registry);

	}


	
	private boolean checkIfAnnotationExists (Variant variant) {
		
//		session.createCriteria(Annotations.class).add(Restrictions.idEq(var.getVariantId().getAnnotations().getAnnotationId()));
		Session session = sf.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Annotation> query = builder.createQuery(Annotation.class);
		Root<Annotation> root = query.from(Annotation.class);
		query.select(root).where(builder.equal(root.get("annotationId"), variant.getVariantId().getAnnotation().getAnnotationId()));
		System.out.println(session.createQuery(query).uniqueResult() != null);
		session.close();
//		query.select(root).where(builder.equal(root.get("start"), start));
		
		return false;
	}
	
	
	public void persistVariant (Variant variant) {
		if (session == null || !session.isOpen()) {
			session = sf.openSession();
		} 
		session.beginTransaction();
		session.saveOrUpdate(variant.getVariantId().getAnnotation());
		session.saveOrUpdate(variant);
		session.getTransaction().commit();
		session.close();

	}
	
	

	public void persistNewVariant(Variant variant) {
		if (session == null || !session.isOpen()) {
			session = sf.openSession();
		} 
		session.beginTransaction();
		checkIfAnnotationExists(variant);
		if (!checkIfAnnotationExists(variant)) {
			session.saveOrUpdate(variant.getVariantId().getAnnotation());
		}
		session.saveOrUpdate(variant);
		session.getTransaction().commit();
//		session.close();


	}


	public void closeSessions () {
		if (session != null) {
			session.close();
		}
	}




	public List<Variant> retrieveVariantsByPatient (PatientInfo patInfo, RunInfo runInfo){
		if (session == null || !session.isOpen()) {
			session = sf.openSession();
		} 
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);



		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));

		query.where(finalPred);
		List<Variant> varList = session.createQuery(query).getResultList();

		return varList;
	}





	//	public List<Variants> retrieveVariantByAnnotation (VariantId varId) {
	//		session = sf.openSession();
	//		session.beginTransaction();
	//		CriteriaBuilder builder = session.getCriteriaBuilder();
	//		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
	//		Root<Variants> root = query.from(Variants.class);
	//		
	//		query.select(root).where(builder.equal(root.get("variantId"), varId));
	//		
	//		List<Variants> varList = session.createQuery(query).getResultList();
	//		session.close();
	//		
	//		return varList;
	//	}
	//	
	//	
	//	
	//	
	//	
	//	public List<Variants> retrieveVariantByPosition (String chr, Integer start, Integer end, String ref, String alt) {
	//		session = sf.openSession();
	//		session.beginTransaction();
	//		CriteriaBuilder builder = session.getCriteriaBuilder();
	//		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
	//		Root<Variants> root = query.from(Variants.class);
	//		query.select(root).where(builder.equal(root.get("start"), start));
	//		
	//		List<Variants> varList = session.createQuery(query).getResultList();
	//		session.close();
	//		
	//		return varList;
	//	}






}
