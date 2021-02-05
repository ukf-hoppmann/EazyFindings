package de.hoppmann.databases.dataDB.seqManager;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaConfigurations;

public class SeqManagerDB extends MariaConfigurations {

//	private Configuration configuration;
//	private ServiceRegistry registry;
//	private SessionFactory sessionFactory;
//
//
//	public SeqManagerDB () {
//		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
//				.addAnnotatedClass(PatientInfo.class)
//				.addAnnotatedClass(RunInfo.class)
//				.addAnnotatedClass(FilterInfo.class)
//				.addAnnotatedClass(Variant.class)
//				.addAnnotatedClass(Annotation.class)
//				.addAnnotatedClass(AnnotationNotes.class);
//
//		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
//
//		sessionFactory = configuration.buildSessionFactory(registry);
//	}



	
	public List<RunInfo> getRunsByRunNumber(String runNumber) {
		
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root).where(builder.equal(root.get("runNumber"), runNumber));
		List<RunInfo> runInfoList = s.createQuery(query).getResultList();
		s.close();
		return runInfoList;
	}
	
	
	
	
	
	public PatientInfo getPatInfoByPatId (String fid, String iid) {
		
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		Root<PatientInfo> root = query.from(PatientInfo.class);
		
		Predicate finalPred = builder.conjunction();
		finalPred = builder.and(finalPred, builder.equal(root.get("fid"), fid));
		finalPred = builder.and(finalPred, builder.equal(root.get("iid"), iid));
		
		query.where(finalPred);
		PatientInfo patInfo = s.createQuery(query).getSingleResult();
		return patInfo;
	}
	
	
	
	
	
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public List<String> getRunNumberList() {
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root.get("runNumber")).distinct(true);
		List runNumberList = s.createQuery(query).getResultList();
		s.close();
		return runNumberList;
	}
	
	
	
	
	

	public List<FilterInfo> getFilterInfoList (RunInfo runInfo) {
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<FilterInfo> query = builder.createQuery(FilterInfo.class);
		Root<FilterInfo> root = query.from(FilterInfo.class);
		query.select(root).where(builder.equal(root.get("runInfo"), runInfo));
		List<FilterInfo> filterInfoList = s.createQuery(query).list();
		s.close();
		return filterInfoList;

	}



	public List<RunInfo> getRunInfoList (PatientInfo patInfo) {
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<RunInfo> query = builder.createQuery(RunInfo.class);
		Root<RunInfo> root = query.from(RunInfo.class);
		query.select(root).where(builder.equal(root.get("patientInfo"), patInfo));
		List<RunInfo> runInfoList = s.createQuery(query).list();
		s.close();
		return runInfoList;
	}





	public List<PatientInfo> getPatientInfoList () {

		Session s = sessionFactory.openSession();
		s.beginTransaction();

		CriteriaBuilder builder = s.getCriteriaBuilder();
		CriteriaQuery<PatientInfo> query = builder.createQuery(PatientInfo.class);
		query.from(PatientInfo.class);

		List<PatientInfo> patList = s.createQuery(query).getResultList();
		s.close();

		return patList;
	}



	public void remove (PatientInfo patInfo) {
		List<RunInfo> runInfoList = getRunInfoList(patInfo);
		for (RunInfo curRunInfo : runInfoList) {
			remove(curRunInfo);
		}
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.remove(patInfo);
		s.getTransaction().commit();
		s.close();
	}


	public void remove (RunInfo runInfo) {
		List<FilterInfo> filterInfoList = getFilterInfoList(runInfo);
		for (FilterInfo curFilterInfo : filterInfoList) {
			remove(curFilterInfo);
		}
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.remove(runInfo);
		s.getTransaction().commit();;
		s.close();
	}



	public void remove (FilterInfo filterInfo) {
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.remove(filterInfo);
		s.getTransaction().commit();
		s.close();

	}


	public void persist (PatientInfo patInfo) {

		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.saveOrUpdate(patInfo);
		s.getTransaction().commit();
		s.close();	
	}


	public void persist (PatientInfo patInfo, RunInfo runInfo) {

		runInfo.setPatientInfo(patInfo);
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.saveOrUpdate(runInfo);
		s.getTransaction().commit();;
		s.close();

	}



	public void persist (RunInfo runInfo, FilterInfo filterInfo) {
		filterInfo.setRunInfo(runInfo);
		Session s = sessionFactory.openSession();
		s.beginTransaction();
		s.saveOrUpdate(filterInfo);
		s.getTransaction().commit();
		s.close();
	}





}
