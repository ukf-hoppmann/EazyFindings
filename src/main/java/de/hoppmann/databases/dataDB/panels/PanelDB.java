package de.hoppmann.databases.dataDB.panels;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * @author hoppmann
 *
 */
public class PanelDB {



	private Configuration configuration;
	private ServiceRegistry registry;
	private SessionFactory sf;




	public PanelDB() {
		configuration = new Configuration().configure("hibernate/hibernateConfigDBSqlite.cfg.xml")
				.addAnnotatedClass(Panel.class)
				.addAnnotatedClass(Disease.class);

		registry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();

		sf = configuration.buildSessionFactory(registry);
	}





	
	private void storeLastModified (Panel panel) {
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		
		panel.setLastUpdate(dtf.format(localDate));
		
	}
	
	
	
	public void deleteDisease (Disease disease) {
		
		
		Session session = sf.openSession();
		session.beginTransaction();
		session.delete(disease);
		session.getTransaction().commit();
		session.close();
		
	}
	
	
	
	
	
	public void deletePanel (Panel panel) {
		panel.setDisease(null);
		Session session = sf.openSession();
		session.beginTransaction();
		session.delete(panel);
		session.getTransaction().commit();
		session.close();
		
	}
	
	
	
	
	


	public List<String> getDiseaseNameList () {

		List<Disease> diseaseList = getDiseaseList();
		List<String> diseaseNameList = new ArrayList<String>();
		for (Disease disease : diseaseList) {
			diseaseNameList.add(disease.getDiseaseName());
		}


		return diseaseNameList;
	}








	public List<String> getPanelNameList (Disease disease) {

		List<String> panelNameList = new ArrayList<String>();
		if (disease == null ) {
			return panelNameList;
		}

		List<Panel> panelList = getPanelList(disease);
		for (Panel panel : panelList) {
			panelNameList.add(panel.getPanelName());
		}

		return panelNameList;
	}

	
	
	
	
	public Map<String, Long> getGenePanelsAsMap (Disease disease) {
		
		Map<String, Long> panelMap = new HashMap<String, Long>();
		
		if (disease == null) {
			return panelMap;
		}
		
		for (Panel panel : getPanelList(disease)) {
			panelMap.put(panel.getPanelName(), panel.getPanelId());
		}
		
		return panelMap;
		
		
	}
	
	
	public Set<String> getAllPanelsAsSet() {
		Set<String> allPanels = new HashSet<String>();
		for (Disease curDisease : getDiseaseList()) {
			for (Panel curPanel : getPanelList(curDisease)) {
				allPanels.add(curPanel.getPanelName());
			}
		}
		return allPanels;
	}

	public Map<String, Long> getAllPanelsAsMap() {
		Map <String, Long> allPanels = new HashMap<String, Long>();
		
		for (Disease curDisease : getDiseaseList()) {
			allPanels.putAll(getGenePanelsAsMap(curDisease));
		}
		
		return allPanels;
	}




	public void persist (Disease disease, Panel panel) {

		storeLastModified(panel);
		panel.setDisease(disease);
		
		Session session = sf.openSession();
		session.beginTransaction();
		session.saveOrUpdate(panel);
		session.getTransaction().commit();
		session.close();

	}
	
	
	
	public void persistPanel (Panel panel) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		session.saveOrUpdate(panel);
		session.getTransaction().commit();
		session.close();
		
	}






	public List<Disease> getDiseaseList() {

		Session session = sf.openSession();
		session.beginTransaction();

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Disease> criteriaQuery = builder.createQuery(Disease.class);
		criteriaQuery.from(Disease.class);

		List<Disease> diseaseList = session.createQuery(criteriaQuery).list();
		session.close();

		return diseaseList;


	}



	public Disease getDiseaseByName (String diseaseName) {

		Session session = sf.openSession();
		session.beginTransaction();
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Disease> query = builder.createQuery(Disease.class);
		
		Root<Disease> root = query.from(Disease.class);
		query.select(root).where(builder.equal(root.get("diseaseName"), diseaseName));
		
		Disease disease = session.createQuery(query).getSingleResult();

		session.close();
		return disease;
	}




	public List<Panel> getPanelList (Disease disease) {

		Session session = sf.openSession();
		session.beginTransaction();

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Panel> query = builder.createQuery(Panel.class);
		Root<Panel> root = query.from(Panel.class);

		query.select(root).where(builder.equal(root.get("disease"), disease));

		List<Panel> panelList = session.createQuery(query).list();
		session.close();

		return panelList;

	}
	
	
	
	
	public Panel getPanelByName (String panelName, Disease disease) {
		
		Session session = sf.openSession();
		session.beginTransaction();
		
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Panel> query = builder.createQuery(Panel.class);
		Root<Panel> root = query.from(Panel.class);
		
		Predicate predicatePanelName =  builder.equal(root.get("panelName"), panelName);
		Predicate predicateDiseaseId = builder.equal(root.get("disease"), disease);
		Predicate predicateResult = builder.and(predicatePanelName, predicateDiseaseId);
		
		query.select(root).where(predicateResult);
		
		Panel panel = session.createQuery(query).getSingleResult();
		
		session.close();
		
		return panel;
		
	}

	
	
	public Set<String> getAllGenesOfDisease (String diseaseName) {
		
		Disease disease = getDiseaseByName(diseaseName);
		
		Set<String> geneSet = new HashSet<String>();
		
		for (Panel curPanel : getPanelList(disease)) {
			geneSet.addAll(curPanel.getGeneNamesAsSet());
			
		}
		
		
		return geneSet;
		
	}








}
