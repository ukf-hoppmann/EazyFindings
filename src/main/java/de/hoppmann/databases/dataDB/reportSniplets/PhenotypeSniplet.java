package de.hoppmann.databases.dataDB.reportSniplets;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "phenotypeSniplet")
public class PhenotypeSniplet {
	
	
	@Id
	private String phenotypeName;
	@Lob
	private String sniplet;
	private String lastModified;

	
	public String getPhenotypeName() {
		return phenotypeName;
	}
	public void setPhenotypeName(String phenotypeName) {
		this.phenotypeName = phenotypeName;
	}
	public String getSniplet() {
		return sniplet;
	}
	public void setSniplet(String sniplet) {
		this.sniplet = sniplet;
	}
	public String getLastModified() {
		return lastModified;
	}
	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}

}
