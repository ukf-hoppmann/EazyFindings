package de.hoppmann.databases.dataDB.variants;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import de.hoppmann.databases.dataDB.variants.Variant.VariantId;

public class VariantDB extends MariaDbConfigurations {


	private Integer numberOfPatientsWithEntries;
	private Session session;



	public VariantDB (Session session) {
		this.session = session; 
	}



	public List<PatientInfo> getPatientByVariant(VariantId varId) {

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root.get("variantId").get("patientInfo"));
		List<PatientInfo> patInfoList = session.createQuery(query).getResultList();
		return patInfoList;

	}



	
	
	
	public List <Annotation> getAllAnnotations () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Annotation> query = builder.createQuery(Annotation.class);
		Root<Annotation> root = query.from(Annotation.class);
		query.select(root);
		return session.createQuery(query).getResultList();
	}
	
	
	



	private void loadNumberOfPatWithEntries () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root.get("variantId").get("patientInfo")).distinct(true);
		numberOfPatientsWithEntries = session.createQuery(query).getResultList().size();
	}


	public int getNumberOfPatientsWithEntries() {
		if (numberOfPatientsWithEntries == null) {
			loadNumberOfPatWithEntries();
		}
		return numberOfPatientsWithEntries;
	}


	public List<Variant> getVariantByAnnotation(Annotation annotation) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root).where(builder.equal(root.get("variantId").get("annotation"), annotation));
		List<Variant> varList = session.createQuery(query).getResultList();
		return varList;
	}

	
	
	public List<Variant> getVariantListByPatientAndRun (PatientInfo patInfo, RunInfo runInfo) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);
		
		List<Predicate> predicates = new ArrayList<Predicate>();
		predicates.add(builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		predicates.add(builder.equal(root.get("variantId").get("runInfo"), runInfo));
		
		query.select(root).where(predicates.toArray(new Predicate[] {}));
		try {
			return session.createQuery(query).getResultList();	
		} catch (Exception e) {
			return null;
		}
	}
	
	
	
	

	public int getVariantCount (Annotation annotation) {
		return getVariantByAnnotation(annotation).size();
	}





	private boolean checkIfAnnotationExists (Variant variant) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Annotation> query = builder.createQuery(Annotation.class);
		Root<Annotation> root = query.from(Annotation.class);
		boolean exists = query.select(root).where(builder.equal(root.get("annotationId"), variant.getVariantId().getAnnotation().getAnnotationId())) != null;
		return exists;
	}

	
	
	public void persistAnnotationsAsBatch (List<Annotation> annoList) {
		session.beginTransaction();
		int i = 0;
		for (Annotation curAnno : annoList) {
			session.saveOrUpdate(curAnno);
			i++;
			if (i % 1000 == 0)
				session.flush();
		}
		session.flush();
		session.getTransaction().commit();
	}
	
	
	
	public void removeVariant(Variant var) {
		
		session.beginTransaction();
		session.remove(var);
		session.getTransaction().commit();
		
	}




	public void persistVariant (Variant variant) {
		session.beginTransaction();
		session.saveOrUpdate(variant.getVariantId().getAnnotation().getAnnotationNotes());
		session.saveOrUpdate(variant);
		session.getTransaction().commit();

	}

	public void persistVariantAsBatch (List<Variant> varList) {
		session.beginTransaction();
		int i = 0;
		for (Variant var : varList) {
			session.saveOrUpdate(var.getVariantId().getAnnotation().getAnnotationNotes());
			session.saveOrUpdate(var);
			i++;
			if (i % 1000 == 0) {
				session.flush();
			}
		}
		session.flush();
		session.getTransaction().commit();
	}




	public void persistNewVariantAsBatch (List<Variant> varList) throws Exception {

		session.beginTransaction();
		int i = 0;
		for (Variant var : varList) {
			session.saveOrUpdate(var.getVariantId().getAnnotation());
			session.saveOrUpdate(var);
			i++;
			if (i % 5000 == 0) {
				session.flush();
			}
		}
		session.flush();
		session.getTransaction().commit();
	}


	public void persistNewVariant(Variant variant) throws Exception {
		session.beginTransaction();
		if (checkIfAnnotationExists(variant)) {
			session.saveOrUpdate(variant.getVariantId().getAnnotation());
		} else {
			session.saveOrUpdate(variant.getVariantId().getAnnotation());
			session.saveOrUpdate(variant.getVariantId().getAnnotation().getAnnotationNotes());
		}
		session.saveOrUpdate(variant);
		session.getTransaction().commit();

	}




	public List<Variant> retrieveVariantsByPatient (PatientInfo patInfo, RunInfo runInfo){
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



	public boolean patientHasVariants (PatientInfo patInfo, RunInfo runInfo) {

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Long> query = builder.createQuery(Long.class);
		Root<Variant> root = query.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));

		query.select(builder.count(root));
		query.where(finalPred);
		
		if (session.createQuery(query).getSingleResult() > 0)
			return true;
		else
			return false;
	}











}
