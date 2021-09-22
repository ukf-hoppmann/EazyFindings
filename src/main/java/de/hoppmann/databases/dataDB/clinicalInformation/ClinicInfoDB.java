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
	
	
	
	
	public NephroClinicInfo getNephorClinicInfo (PatientInfo patInfo) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<NephroClinicInfo>  query = builder.createQuery(NephroClinicInfo.class);
		Root<NephroClinicInfo> root = query.from(NephroClinicInfo.class);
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
		Root<NephroClinicInfo> root = query.from(NephroClinicInfo.class);
		query.select(root.get("renalUltrasound"));
		return session.createQuery(query).getResultList();
	}
	
	
	
	public List<String> getRenalBiobsyChoices () {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<String> query = builder.createQuery(String.class);
		Root<NephroClinicInfo> root = query.from(NephroClinicInfo.class);
		query.select(root.get("renalBiopsy"));
		return session.createQuery(query).getResultList();
	}
	
	
	
	
	
	public void persist (NephroClinicInfo nephroClinicInfo) {
		session.beginTransaction();
		session.saveOrUpdate(nephroClinicInfo);
		session.getTransaction().commit();
	}
	
	
	
	
}
