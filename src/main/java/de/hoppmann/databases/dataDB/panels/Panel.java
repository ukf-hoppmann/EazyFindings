/**
 * 
 */
package de.hoppmann.databases.dataDB.panels;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.sun.istack.NotNull;

/**
 * @author hoppmann
 *
 */


@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"panelName", "panelId"}), name = "panel")
@Entity
public class Panel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long panelId;

	@NotNull
	private String panelName;
	@Lob
	private String geneNames;
	@Lob
	private String requiredGenes;
	@Basic
	private LocalDate lastUpdate;
	@Lob
	private String hpoTerms;
	
	@Basic
	private Boolean approved;
	

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "diseaseId", foreignKey = @ForeignKey(name = "Fk_panel_disease"))
	private Disease disease;



	public Set<String> getRequiredGenesAsSet () {
		if (requiredGenes != null) {
			return new HashSet<String>(Arrays.asList(requiredGenes.split(";")));
		} else {
			return new HashSet<String>();
		}
	}

	public void setRequiredGenesAsSet(Set<String> geneNames) {
		if (geneNames != null) {
			Set<String> requiredGenesSet = new HashSet<String>();
			for (String curGeneName : geneNames) {
				String cleanGeneName = curGeneName.replaceAll("\\s+", "");
				requiredGenesSet.add(cleanGeneName);
			}
			this.requiredGenes = String.join(";", requiredGenesSet);
		} else {
			this.requiredGenes = null;
		}
	}

	public String getPanelName() {
		return panelName;
	}
	public void setPanelName(String panelName) {
		this.panelName = panelName;
	}
	public Set<String> getGeneNamesAsSet() {
		return new HashSet<String>(Arrays.asList(geneNames.split(";")));
	}
	public void setGeneNamesAsSet(Set<String> geneNames) {
		Set<String> cleanGeneNameSet = new HashSet<String>();
		for (String curGeneName : geneNames) {
			String cleanGeneName = curGeneName.replaceAll("\\s+", "");
			cleanGeneNameSet.add(cleanGeneName);
		}

		this.geneNames = String.join(";", cleanGeneNameSet);
	}

	
	public long getPanelId() {
		return panelId;
	}
	public void setPanelId(long panelId) {
		this.panelId = panelId;
	}
	public Disease getDisease() {
		return disease;
	}
	public void setDisease(Disease disease) {
		this.disease = disease;
	}

	public LocalDate getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(LocalDate lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public List<String> getHpoTermsAsList() {
		if (hpoTerms != null) {
			return Arrays.asList(hpoTerms.split(";"));
		} else {
			return new LinkedList<>();
		}
	}

	public void setHpoTerms(List<String> hpoTermsList) {
		this.hpoTerms = String.join(";", hpoTermsList);
	}
	
	public Boolean isApproved() {
		if (approved == null) {
			return false;
		} else {
			return approved;
		}
	}
	
	public void setApproved(Boolean approved) {
		this.approved = approved;
	}








}
