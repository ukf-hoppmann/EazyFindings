package de.hoppmann.databases.dataDB.panels;

import java.time.LocalDate;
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

import de.hoppmann.databases.MariaDbConfigurations;

/**
 * @author hoppmann
 *
 */
public class PanelDB extends MariaDbConfigurations {



//	private Session session;





//	public PanelDB(Session session) {
//		super();
//		this.session = session;
//	}



	private void storeLastModified (Panel panel) {
		panel.setLastUpdate(LocalDate.now());
	}



	public void deleteDisease (Disease disease) {
		List<Panel> panelList = getPanelList(disease);

		session.beginTransaction();
		session.delete(disease);
		for (Panel panel : panelList) {
			session.delete(panel);
		}
		session.getTransaction().commit();
	}





	public void deletePanel (Panel panel) {
		panel.setDisease(null);
		session.beginTransaction();
		session.delete(panel);
		session.getTransaction().commit();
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
	
	
	public boolean panelExists (String diseaseName, String panelName) {
		Disease disease = getDiseaseByName(diseaseName);
		Panel panel = getPanelByName(panelName, disease);
		if (disease != null && panel != null)
			return true;
		else
			return false;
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

		session.beginTransaction();
		session.saveOrUpdate(panel);
		session.saveOrUpdate(disease);
		session.getTransaction().commit();

	}



	public void persistPanel (Panel panel) {

		session.beginTransaction();
		session.saveOrUpdate(panel);
		session.getTransaction().commit();

	}






	public List<Disease> getDiseaseList() {

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Disease> criteriaQuery = builder.createQuery(Disease.class);
		criteriaQuery.from(Disease.class);
		List<Disease> diseaseList = session.createQuery(criteriaQuery).list();
		return diseaseList;
	}



	public Disease getDiseaseByName (String diseaseName) {
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Disease> query = builder.createQuery(Disease.class);
		Root<Disease> root = query.from(Disease.class);
		query.select(root).where(builder.equal(root.get("diseaseName"), diseaseName));
		try {
			return session.createQuery(query).getSingleResult();	
		} catch (Exception e) {
			return null;
		}
	}




	public List<Panel> getPanelList (Disease disease) {

		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Panel> query = builder.createQuery(Panel.class);
		Root<Panel> root = query.from(Panel.class);

		query.select(root).where(builder.equal(root.get("disease"), disease));

		List<Panel> panelList = session.createQuery(query).list();

		return panelList;

	}




	public Panel getPanelByName (String panelName, Disease disease) {

	
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Panel> query = builder.createQuery(Panel.class);
		Root<Panel> root = query.from(Panel.class);

		Predicate predicatePanelName =  builder.equal(root.get("panelName"), panelName);
		Predicate predicateDiseaseId = builder.equal(root.get("disease"), disease);
		Predicate predicateResult = builder.and(predicatePanelName, predicateDiseaseId);

		query.select(root).where(predicateResult);
		
		try {
			return session.createQuery(query).getSingleResult();	
		} catch (Exception e) {
			return null;
		}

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
