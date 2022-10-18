package de.hoppmann.databases.dataDB.variants;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import de.hoppmann.databases.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class VariantDB extends MariaDbConfigurations {


	private Integer numberOfPatientsWithEntries;
	
	
	
	
	
	
	public List<Variant> getClinvarPathogenicVariantsByPatientAndRun(PatientInfo patInfo, RunInfo runInfo) {
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));
		
		Predicate pathoSearch1 =  builder.like(root.get("variantId").get("annotation").get("clinVarSignificance"), "%|Pathogenic%");
		Predicate pathoSearch2 =  builder.like(root.get("variantId").get("annotation").get("clinVarSignificance"), "Pathogenic%");
		finalPred = builder.and(finalPred, builder.or(pathoSearch1, pathoSearch2));
		
		query.select(root).where(finalPred);
		
		return session.createQuery(query).getResultList();
		
	}
	
	
	
	
	
	public List<String> getAllGenesAsList() {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<Annotation> root = query.from(Annotation.class);
		query.select(root.get("geneName")).distinct(true);
		return session.createQuery(query).getResultList();
	}
	
	
	
	
	public List<Variant> getStoredVariantByPatientAndRun (PatientInfo patInfo, RunInfo runInfo) {
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));
		finalPred = builder.and(finalPred, builder.isTrue(root.get("selected")));
		
		query.select(root).where(finalPred);
		return session.createQuery(query).getResultList();
	}
	
	
	
	public List<PatientInfo> getPatientByGeneList(List<String> geneList) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);

		
		List<Predicate> predList = new ArrayList<>();
		for (String curGene : geneList) {
			predList.add(builder.like(root.get("variantId").get("annotation").get("geneName"), "%" + curGene + "%"));
		}
		query.select(root.get("variantId").get("patientInfo")).where(builder.or(predList.toArray(new Predicate[] {}))).distinct(true);
		return session.createQuery(query).getResultList();
	}
	
	
	
	
	public List <Annotation> getAllAnnotations () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Annotation> query = builder.createQuery(Annotation.class);
		Root<Annotation> root = query.from(Annotation.class);
		query.select(root);
		return session.createQuery(query).getResultList();
	}
	
	
	



	private void getNumberOfPatWithEntries () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<Variant> root = query.from(Variant.class);
		query.select(root.get("variantId").get("patientInfo")).distinct(true);
		numberOfPatientsWithEntries = session.createQuery(query).getResultList().size();
	}


	public int getNumberOfPatientsWithEntries() {
		if (numberOfPatientsWithEntries == null) {
			getNumberOfPatWithEntries();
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

	
	
	public Long getNumOfHetVariantsByAnnotation (Annotation annotation) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Long> query = builder.createQuery(Long.class);
		Root<Variant> root = query.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("annotation"), annotation));
		finalPred = builder.and(finalPred, builder.equal(root.get("gtType"), "1"));
		
		query.select(builder.count(root));
		query.where(finalPred);
		
		return session.createQuery(query).getSingleResult();
	}
	
	
	
	
	public Long getNumOfHomVariantsByAnnotation (Annotation annotation) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Long> query = builder.createQuery(Long.class);
		Root<Variant> root = query.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("annotation"), annotation));
		finalPred = builder.and(finalPred, builder.equal(root.get("gtType"), "3"));
		
		query.select(builder.count(root));
		query.where(finalPred);
		
		return session.createQuery(query).getSingleResult();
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


	public List<Variant> retrieveVariantsByPatientWithPrefilter (PatientInfo patInfo, RunInfo runInfo, Double mafFilter, String impact, Set<String> geneSet){
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Variant> query = builder.createQuery(Variant.class);
		Root<Variant> root = query.from(Variant.class);

		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));

		if (mafFilter != null) {
			List<Predicate> mafList = new ArrayList<>();
			mafList.add(builder.lessThanOrEqualTo(root.get("variantId").get("annotation").get("gnomadAltFreqAll"), mafFilter));
			mafList.add(builder.isNull(root.get("variantId").get("annotation").get("gnomadAltFreqAll")));
			finalPred = builder.and(finalPred, builder.or(mafList.toArray(new Predicate[] {})));
			
			mafList.add(builder.lessThanOrEqualTo(root.get("variantId").get("annotation").get("gnomadAltFreqNfe"), mafFilter));
			mafList.add(builder.isNull(root.get("variantId").get("annotation").get("gnomadAltFreqNfe")));
			finalPred = builder.and(finalPred, builder.or(mafList.toArray(new Predicate[] {})));
			
			mafList.add(builder.lessThanOrEqualTo(root.get("variantId").get("annotation").get("gnomadAltFreqAfr"), mafFilter));
			mafList.add(builder.isNull(root.get("variantId").get("annotation").get("gnomadAltFreqAfr")));
			finalPred = builder.and(finalPred, builder.or(mafList.toArray(new Predicate[] {})));
			
			mafList.add(builder.lessThanOrEqualTo(root.get("variantId").get("annotation").get("gnomadAltFreqEas"), mafFilter));
			mafList.add(builder.isNull(root.get("variantId").get("annotation").get("gnomadAltFreqEas")));
			finalPred = builder.and(finalPred, builder.or(mafList.toArray(new Predicate[] {})));
			
			mafList.add(builder.lessThanOrEqualTo(root.get("variantId").get("annotation").get("gnomadAltFreqSas"), mafFilter));
			mafList.add(builder.isNull(root.get("variantId").get("annotation").get("gnomadAltFreqSas")));
			finalPred = builder.and(finalPred, builder.or(mafList.toArray(new Predicate[] {})));
		}
		
		
		
		
		List<Predicate> predArray = new ArrayList<Predicate>();
		switch (impact) {
		case "LOW":
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "LOW"));
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "MED"));
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "HIGH"));
			break;
		
		case "MED":
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "MED"));
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "HIGH"));
			predArray.add(builder.like(root.get("variantId").get("annotation").get("clinVarSignificance"), "%Pathogenic%"));
			break;
			
		case "HIGH":
			predArray.add(builder.equal(root.get("variantId").get("annotation").get("impactSeverity"), "HIGH"));
			predArray.add(builder.like(root.get("variantId").get("annotation").get("clinVarSignificance"), "%Pathogenic%"));
			break;
		}
		
		Predicate impactPred = builder.or(predArray.toArray(new Predicate[] {}));
		finalPred = builder.and(finalPred, impactPred);
		
		
		
		
		
		List<Predicate> genePredList = new ArrayList<>();
		if (geneSet != null) {
			
			for (String curGene : geneSet) {
				genePredList.add(builder.like(root.get("variantId").get("annotation").get("geneName"), "%" + curGene + "%"));
			}
		}
		Predicate genePred = builder.or(genePredList.toArray(new Predicate[] {}));
		if (genePredList.size() > 0)
			finalPred = builder.and(finalPred, genePred);
		
		
		
		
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
	
	
	public Integer removeVarByPatientAndRun (PatientInfo patInfo, RunInfo runInfo) {
		session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaDelete<Variant> delete = builder.createCriteriaDelete(Variant.class);
		Root<Variant> root = delete.from(Variant.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("patientInfo"), patInfo));
		finalPred = builder.and(finalPred, builder.equal(root.get("variantId").get("runInfo"), runInfo));
		
		delete.where(finalPred);
		int delCount = session.createQuery(delete).executeUpdate();
		session.getTransaction().commit();
		return delCount;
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












}