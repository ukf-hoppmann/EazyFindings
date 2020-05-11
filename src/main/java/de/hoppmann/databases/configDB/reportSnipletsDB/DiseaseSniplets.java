package de.hoppmann.databases.configDB.reportSnipletsDB;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.sun.istack.NotNull;

@Entity
@Table (name = "diseaseSniplets")
public class DiseaseSniplets {

	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long diseaseSnipletId;
	
	
	@NotNull
	private String diseaseName;
	private String diseaseSniplet;
	private String lastUpdate;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	private GeneSniplets geneSniplets;

	
	
	
	
	
	
	
	public long getDiseaseSnipletId() {
		return diseaseSnipletId;
	}

	public void setDiseaseSnipletId(long diseaseSnipletId) {
		this.diseaseSnipletId = diseaseSnipletId;
	}

	public String getDiseaseName() {
		return diseaseName;
	}

	public void setDiseaseName(String diseaseName) {
		this.diseaseName = diseaseName;
	}

	public String getDiseaseSniplet() {
		return diseaseSniplet;
	}

	public void setDiseaseSniplet(String diseaseSniplet) {
		this.diseaseSniplet = diseaseSniplet;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public GeneSniplets getGeneSniplets() {
		return geneSniplets;
	}

	public void setGeneSniplets(GeneSniplets geneSniplets) {
		this.geneSniplets = geneSniplets;
	}
	
	


	
	
	
	
}
