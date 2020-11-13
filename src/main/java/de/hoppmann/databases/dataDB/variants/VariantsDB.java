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

public class VariantsDB {


	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;
//	private Session session;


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
		Session session = sf.openSession();

		session.beginTransaction();
		session.saveOrUpdate(variant.getVariantId().getAnnotations());
		session.saveOrUpdate(variant);
		session.getTransaction().commit();
		session.close();


	}


	public void closeSessions () {
//		if (session != null) {
//			session.close();
//		}
	}




	public List<Variants> retrieveVariantsByPatient (PatientInfo patInfo, RunInfo runInfo){
		Session session = sf.openSession();
		//		if (session == null) {
//			session = sf.openSession();
//		} 
		
		
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variants> query = builder.createQuery(Variants.class);
		Root<Variants> root = query.from(Variants.class);



		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));

		query.where(finalPred);
		List<Variants> varList = session.createQuery(query).getResultList();
		session.close();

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
