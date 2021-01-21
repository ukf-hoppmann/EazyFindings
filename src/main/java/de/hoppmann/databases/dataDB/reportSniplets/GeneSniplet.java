package de.hoppmann.databases.dataDB.reportSniplets;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;


@Entity
@Table(name = "geneSniplet")
public class GeneSniplet {

	@Id
	private String geneName;
	@Lob
	private String sniplet;
	private String lastModified;


	public String getGeneName() {
		return geneName;
	}
	public void setGeneName(String geneName) {
		this.geneName = geneName;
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
