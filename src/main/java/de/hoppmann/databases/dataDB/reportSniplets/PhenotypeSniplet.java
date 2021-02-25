package de.hoppmann.databases.dataDB.reportSniplets;

import java.time.LocalDate;

import javax.persistence.Basic;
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
	@Basic
	private LocalDate lastModified;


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
	public LocalDate getLastModified() {
		return lastModified;
	}
	public void setLastModified(LocalDate lastModified) {
		this.lastModified = lastModified;
	}

}
