package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;

@Entity
public class PatientAnnotations {

	private Integer gtType;
	private Integer gtDepths;
	
	
	/* 
	 * associate with patient table
	 * associate with run table
	 * associate with variants table
	 */
	
	public Integer getGtType() {
		return gtType;
	}
	public void setGtType(Integer gtType) {
		this.gtType = gtType;
	}
	public Integer getGtDepths() {
		return gtDepths;
	}
	public void setGtDepths(Integer gtDepths) {
		this.gtDepths = gtDepths;
	}
	
	
	
	
	
}
