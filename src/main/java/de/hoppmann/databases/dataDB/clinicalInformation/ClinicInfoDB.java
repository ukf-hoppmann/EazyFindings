package de.hoppmann.databases.dataDB.clinicalInformation;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;

public class ClinicInfoDB extends MariaDbConfigurations {

	private Session session;
	
	public ClinicInfoDB (Session session) {
		this.session = session;
	}
	
	
	
	
	
	
	
	public ClinicalInfo getclinicInfo (PatientInfo patInfo) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<ClinicalInfo>  query = builder.createQuery(ClinicalInfo.class);
		Root<ClinicalInfo> root = query.from(ClinicalInfo.class);
		query.select(root).where(builder.equal(root.get("patientInfo"), patInfo));
		try {
			return session.createQuery(query).getSingleResult();
		} catch (Exception e) {
			return null;
		}
	}
	
	
	
	
	public List<String> getRenalUltrasoundChoices () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<ClinicalInfo> root = query.from(ClinicalInfo.class);
		query.select(root.get("renalUltrasound"));
		return session.createQuery(query).getResultList();
	}
	
	
	
	public List<String> getRenalBiobsyChoices () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<ClinicalInfo> root = query.from(ClinicalInfo.class);
		query.select(root.get("renalBiopsy"));
		return session.createQuery(query).getResultList();
	}
	
	
	public List<String> getProbeList () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<ClinicalInfo> root = query.from(ClinicalInfo.class);
		query.select(root.get("probe")).distinct(true);
		return session.createQuery(query).getResultList();
	}
	
	
	public List<String> getDiseaseList() {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<ClinicalInfo> root = query.from(ClinicalInfo.class);
		query.select(root.get("disease")).distinct(true);
		return session.createQuery(query).getResultList();
	}
	
	
	
	
	public void persist (ClinicalInfo clinicInfo) {
		session.beginTransaction();
		session.saveOrUpdate(clinicInfo);
		session.getTransaction().commit();
	}
	
	
	
	
}
