package de.hoppmann.databases.configDB.reportSnipletsDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.sun.istack.NotNull;

@Entity
@Table (name = "findingsSnipletsPhenotypes")
public class PhenotypeSniplet {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long phenotypeId;
	
	@NotNull
	private String phenotypeName;
	private String phenotypeSniplet;
	private String lastUpdate;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@NotNull
	private GeneSniplet geneSniplets;

	public String getPhenotypeName() {
		return phenotypeName;
	}

	public void setPhenotypeName(String phenotypeName) {
		this.phenotypeName = phenotypeName;
	}

	public String getPhenotypeSniplet() {
		return phenotypeSniplet;
	}

	public void setPhenotypeSniplet(String phenotypeSniplet) {
		this.phenotypeSniplet = phenotypeSniplet;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public GeneSniplet getGeneSniplets() {
		return geneSniplets;
	}

	public void setGeneSniplets(GeneSniplet geneSniplets) {
		this.geneSniplets = geneSniplets;
	}

	
	
	
	
}
