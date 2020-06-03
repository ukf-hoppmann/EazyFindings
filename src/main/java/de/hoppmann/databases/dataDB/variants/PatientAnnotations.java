package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class PatientAnnotations {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer gtType;
	private Integer gtDepths;
	
	
	/* 
	 * associate with patient table
	 * 	many patient annotations one patient 
	 * 
	 * associate with run table
	 * 	many patient annotations one run 
	 * 
	 * associate with variants table
	 * 	one patient annotation one variant 
	 * 
	 */
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "patientInfoId")
	private PatientInfo patInfo;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "runInfoId")
	private RunInfo runInfo;
	
	@OneToOne
	@JoinColumn(name = "variantId")
	private Variants variant;
	
	
	
	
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
