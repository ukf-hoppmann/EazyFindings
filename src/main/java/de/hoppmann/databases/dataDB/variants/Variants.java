package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long variantId;
	
	private Integer start;
	private Integer end;
	private Integer chr;
	private String ref;
	private String alt;

	
	/*
	 * associate with patient table
	 * 	many variants one patient
	 * 
	 * associate with run table
	 * many variants one run
	 * 
	 * associate with annotation table
	 * one variant one annotation
	 * 
	 * associate with patient annotations
	 * 	one variant one patient annotation
	 */
	
	@ManyToOne
	@JoinColumn(name = "patientInfoId")
	private PatientInfo patInfo;
	
	@ManyToOne
	@JoinColumn(name = "runInfoId")
	private RunInfo runInfo;
	
	@OneToOne
	@JoinColumn(name = "annotationId")
	private Annotations annotations;
	
	@OneToOne
	@JoinColumn(name = "patientAnnotationId")
	private PatientAnnotations patAnno;
	
	
	
	public Integer getStart() {
		return start;
	}
	public void setStart(Integer start) {
		this.start = start;
	}
	public Integer getEnd() {
		return end;
	}
	public void setEnd(Integer end) {
		this.end = end;
	}
	public Integer getChr() {
		return chr;
	}
	public void setChr(Integer chr) {
		this.chr = chr;
	}
	public String getRef() {
		return ref;
	}
	public void setRef(String ref) {
		this.ref = ref;
	}
	public String getAlt() {
		return alt;
	}
	public void setAlt(String alt) {
		this.alt = alt;
	}
	
	
	
	
	
	
	
	
}
