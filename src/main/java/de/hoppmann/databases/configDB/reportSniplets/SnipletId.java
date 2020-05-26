package de.hoppmann.databases.configDB.reportSniplets;

import java.io.Serializable;

import javax.persistence.Embeddable;

@SuppressWarnings("serial")
@Embeddable
public class SnipletId implements Serializable {

	protected String geneName;
	protected String phenotypeName;

	public SnipletId() {
		
	}
	
	public SnipletId(String geneName, String phenotypeName) {
		this.geneName = geneName;
		this.phenotypeName = phenotypeName;
	}
	
	public String getGeneName() {
		return geneName;
	}
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	public String getPhenotypeName() {
		return phenotypeName;
	}
	public void setPhenotypeName(String phenotypeName) {
		this.phenotypeName = phenotypeName;
	}
	
}
