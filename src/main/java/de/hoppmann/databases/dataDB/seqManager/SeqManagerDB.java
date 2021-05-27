package de.hoppmann.databases.dataDB.seqManager;

import java.util.Collections;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;

public class SeqManagerDB extends MariaDbConfigurations {


	Session session;
	public SeqManagerDB (Session session) {
		this.session = session;
	}


	public void closeSession() {
		if (session != null) {
			session.close();
		}
	}

	public List<RunInfo> getRunsByRunNumber(String runNumber) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root).where(builder.equal(root.get("runNumber"), runNumber));
		List<RunInfo> runInfoList = session.createQuery(query).getResultList();
		return runInfoList;
	}



	
	
	public boolean patIdExists(String fid, String iid) {
		
//		if (patInfoId == null) {
			if (getPatInfoByPatId(fid, iid) != null) {
				return true;
			} else {
				return false;
			}
//		} else {
//			PatientInfo patInfo = getPatInfoByPatId(fid, iid);
//			if (patInfo.getFid().equals(fid) && patInfo.getIid().equals(iid) && patInfo.getPatientId().equals(patInfoId)) {
//				return true;
//			} else {
//				return false;
//			}
//		}
	}

	
	


	public PatientInfo getPatInfoByPatId (String fid, String iid) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<PatientInfo> root = query.from(PatientInfo.class);

		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("fid"), fid));
		finalPred = builder.and(finalPred, builder.equal(root.get("iid"), iid));

		query.where(finalPred);
		try {
			return session.createQuery(query).getSingleResult();
		} catch (Exception e) {
			return null;
		}
	}






	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<String> getRunNumberList() {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root.get("runNumber")).distinct(true);
		List runNumberList = session.createQuery(query).getResultList();
		Collections.sort(runNumberList);
		return runNumberList;
	}






	public List<FilterInfo> getFilterInfoList (RunInfo runInfo) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<FilterInfo> query = builder.createQuery(FilterInfo.class);
		Root<FilterInfo> root = query.from(FilterInfo.class);
		query.select(root).where(builder.equal(root.get("runInfo"), runInfo));
		List<FilterInfo> filterInfoList = session.createQuery(query).list();
		return filterInfoList;

	}



	public List<RunInfo> getRunInfoList (PatientInfo patInfo) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root).where(builder.equal(root.get("patientInfo"), patInfo));
		List<RunInfo> runInfoList = session.createQuery(query).list();

		return runInfoList;
	}





	public List<PatientInfo> getPatientInfoList () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		query.from(PatientInfo.class);
		List<PatientInfo> patList = session.createQuery(query).getResultList();
		return patList;
	}



	public void remove (PatientInfo patInfo) {
		List<RunInfo> runInfoList = getRunInfoList(patInfo);
		for (RunInfo curRunInfo : runInfoList) {
			remove(patInfo, curRunInfo);
		}
		session.beginTransaction();
		session.remove(patInfo);
		session.getTransaction().commit();
	}

	
	public void removeVariantsByRunInfo (RunInfo runInfo) {
		VariantDB varDb = DbConnectionHolder.getInstance().getVariantsDB();
		for (Variant curVar : varDb.getVariantListByPatientAndRun(runInfo.getPatientInfo(), runInfo)) {
			varDb.removeVariant(curVar);
		}
	}
	
	public void remove (PatientInfo patInfo, RunInfo runInfo) {
		List<FilterInfo> filterInfoList = getFilterInfoList(runInfo);
		for (FilterInfo curFilterInfo : filterInfoList) {
			remove(curFilterInfo);
		}
		
		removeVariantsByRunInfo(runInfo);
		
		session.beginTransaction();
		session.remove(runInfo);
		session.getTransaction().commit();;
	}



	public void remove (FilterInfo filterInfo) {
		session.beginTransaction();
		session.remove(filterInfo);
		session.getTransaction().commit();

	}


	public void persist (PatientInfo patInfo) {
		session.beginTransaction();
		session.saveOrUpdate(patInfo);
		session.getTransaction().commit();
	}


	public void persist (PatientInfo patInfo, RunInfo runInfo) {
		runInfo.setPatientInfo(patInfo);
		session.beginTransaction();
		session.saveOrUpdate(runInfo);
		session.getTransaction().commit();;

	}



	public void persist (RunInfo runInfo, FilterInfo filterInfo) {
		filterInfo.setRunInfo(runInfo);
		session.beginTransaction();
		session.saveOrUpdate(filterInfo);
		session.getTransaction().commit();
	}





}
