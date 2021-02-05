package de.hoppmann.databases.dataDB.variants;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaConfigurations;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variant.VariantId;

public class VariantDB extends MariaConfigurations {


	//	private Configuration configuration;
	//	private ServiceRegistry registry;
	//	private SessionFactory sessionFactory;
	//	private Session session;
	private Integer numberOfPatientsWithEntries;


	//	public VariantDB() {
	//		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
	//				.addAnnotatedClass(Variant.class)
	//				.addAnnotatedClass(Annotation.class)
	//				.addAnnotatedClass(PatientInfo.class)
	//				.addAnnotatedClass(RunInfo.class)
	//				.addAnnotatedClass(FilterInfo.class)
	//				.addAnnotatedClass(AnnotationNotes.class);
	//
	//
	//		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
	//
	//		sessionFactory = configuration.buildSessionFactory(registry);
	//
	//	}



	
	public List<PatientInfo> getPatientByVariant(VariantId varId) {
		
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);
//		query.select(root).where(builder.equal(root.get("variantId"), varId));
		query.select(root.get("variantId").get("patientInfo"));
		List<PatientInfo> patInfoList = session.createQuery(query).getResultList();
		return patInfoList;
		
	}
	
	
	
//	public List<Variant> getVariantListByPosition () {
//		
//		Session session = sessionFactory.openSession();
//		session.beginTransaction();
//		CriteriaBuilder builder = session.getCriteriaBuilder();
//		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
//		Root<Variant> root = query.from(Variant.class);
//		
////		Predicate finalPred = builder.conjunction();
////		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
////		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));
//
//		Predicate finalPred = builder.conjunction();
//		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("")))
//		
////		query.select(root).where(builder.equal(root, root))
//		
//	}
	
	
	

	private void loadNumberOfPatWithEntries () {
		Session session = sessionFactory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root.get("variantId").get("patientInfo")).distinct(true);
		numberOfPatientsWithEntries = session.createQuery(query).getResultList().size();
		session.close();
	}


	public int getNumberOfPatientsWithEntries() {
		if (numberOfPatientsWithEntries == null) {
			loadNumberOfPatWithEntries();
		}
		return numberOfPatientsWithEntries;
	}


	public List<Variant> getVariantByAnnotation(Annotation annotation) {
		Session session = sessionFactory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root).where(builder.equal(root.get("variantId").get("annotation"), annotation));
		List<Variant> varList = session.createQuery(query).getResultList();
		session.close();
		return varList;
	}


	public int getVariantCount (Annotation annotation) {
		return getVariantByAnnotation(annotation).size();
	}





	private boolean checkIfAnnotationExists (Variant variant) {
		Session session = sessionFactory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Annotation> query = builder.createQuery(Annotation.class);
		Root<Annotation> root = query.from(Annotation.class);
		boolean exists = query.select(root).where(builder.equal(root.get("annotationId"), variant.getVariantId().getAnnotation().getAnnotationId())) != null;
		session.close();
		return exists;
	}





	public void persistVariant (Variant variant) {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		session.saveOrUpdate(variant.getVariantId().getAnnotation().getAnnotationNotes());
		session.saveOrUpdate(variant);
		session.getTransaction().commit();
		session.close();

	}



	public void persistNewVariant(Variant variant) throws Exception {
		Session session = sessionFactory.openSession();
		session.beginTransaction();
		if (checkIfAnnotationExists(variant)) {
			session.saveOrUpdate(variant.getVariantId().getAnnotation());
		} else {
			session.saveOrUpdate(variant.getVariantId().getAnnotation());
			session.saveOrUpdate(variant.getVariantId().getAnnotation().getAnnotationNotes());
		}
		session.saveOrUpdate(variant);
		session.getTransaction().commit();
		session.close();

	}




	public List<Variant> retrieveVariantsByPatient (PatientInfo patInfo, RunInfo runInfo){
		Session session = sessionFactory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);



		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));

		query.where(finalPred);
		List<Variant> varList = session.createQuery(query).getResultList();
		session.close();
		return varList;
	}



	public boolean patientHasVariants (PatientInfo patInfo, RunInfo runInfo) {

		if (retrieveVariantsByPatient(patInfo, runInfo).size() > 0)
			return true;
		else
			return false;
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
