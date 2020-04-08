/**
 * 
 */
package de.hoppmann.databases.configDB.panels;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.sun.istack.NotNull;

/**
 * @author hoppmann
 *
 */



@Entity
@Table(name = "panel")
public class Panel {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long panelId;
	
	@NotNull
	private String panelName;
	private String geneNames;
	private String lastUpdate;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	private Disease disease;
	
	
	
	
	/**
	 * @return the panelName
	 */
	public String getPanelName() {
		return panelName;
	}
	/**
	 * @param panelName the panelName to set
	 */
	public void setPanelName(String panelName) {
		this.panelName = panelName;
	}
	/**
	 * @return the geneNames
	 */
	public Set<String> getGeneNamesAsSet() {
		return new HashSet<String>(Arrays.asList(geneNames.split(";")));
	}
	/**
	 * @param geneNames the geneNames to set
	 */
	public void setGeneNamesAsSet(Set<String> geneNames) {
		Set<String> cleanGeneNameSet = new HashSet<String>();
		for (String curGeneName : geneNames) {
			String cleanGeneName = curGeneName.replaceAll("\\s+", "");
			cleanGeneNameSet.add(cleanGeneName);
		}
		
		this.geneNames = String.join(";", cleanGeneNameSet);
	}
	/**
	 * @return the panelId
	 */
	public long getPanelId() {
		return panelId;
	}
	/**
	 * @param panelId the panelId to set
	 */
	public void setPanelId(long panelId) {
		this.panelId = panelId;
	}
	/**
	 * @return the disease
	 */
	public Disease getDisease() {
		return disease;
	}
	/**
	 * @param disease the disease to set
	 */
	public void setDisease(Disease disease) {
		this.disease = disease;
	}
//	public String getGeneNames() {
//		return geneNames;
//	}
//	public void setGeneNames(String geneNames) {
//		this.geneNames = geneNames;
//	}
	/**
	 * @return the lastUpdate
	 */
	public String getLastUpdate() {
		return lastUpdate;
	}
	/**
	 * @param lastUpdate the lastUpdate to set
	 */
	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}
	
	
	
	
	
	
	
	
	
	
}
