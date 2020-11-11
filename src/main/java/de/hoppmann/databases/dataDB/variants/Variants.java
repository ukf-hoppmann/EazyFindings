package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long varId;
	
	private Integer gtType;
	private Integer gtDepth;
	private String notes = "";
	private Boolean selected;
	private Boolean artifact;
	private Boolean causal;

	
	/*
	 * associate with run table
	 * many variants one run
	 * 
	 * associate with annotation table
	 * many variants one annotation
	 * 
	 * associate with patient annotations
	 * 	one variant one patient annotation
	 */
	

	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumns({
		@JoinColumn(name = "chr", referencedColumnName = "chr"),
		@JoinColumn(name = "start", referencedColumnName = "start"),
		@JoinColumn(name = "end", referencedColumnName = "end"),
		@JoinColumn(name = "ref", referencedColumnName = "ref"),
		@JoinColumn(name = "alt", referencedColumnName = "alt")
	})
	private Annotations annotations;


	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "patientInfoId")
	private PatientInfo patientInfo;
	
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "runInfoId")
	private RunInfo runInfo;
	

	
	
	private boolean checkForNotes() {
		if (notes.isEmpty() || notes.equals("")) {
			return false;
		} else {
			return true;
		}

	}

	public Boolean hasNotes() {
		return checkForNotes();
	}

	
	
	
	
	
	
	
	
	
	
	public RunInfo getRunInfo() {
		return runInfo;
	}

	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}

	public Long getVarId() {
		return varId;
	}

	public void setVarId(Long varId) {
		this.varId = varId;
	}

	public PatientInfo getPatientInfo() {
		return patientInfo;
	}

	public void setPatientInfo(PatientInfo patientInfo) {
		this.patientInfo = patientInfo;
	}

	public Boolean getArtifact() {
		return artifact;
	}

	public void setArtifact(Boolean artifact) {
		this.artifact = artifact;
	}

	public Boolean getCausal() {
		return causal;
	}

	public void setCausal(Boolean causal) {
		this.causal = causal;
	}

	public Integer getGtType() {
		return gtType;
	}


	public void setGtType(Integer gtType) {
		this.gtType = gtType;
	}


	public Integer getGtDepth() {
		return gtDepth;
	}


	public void setGtDepth(Integer gtDepth) {
		this.gtDepth = gtDepth;
	}


	public Annotations getAnnotations() {
		return annotations;
	}


	public void setAnnotations(Annotations annotations) {
		this.annotations = annotations;
	}



	public String getNotes() {
		return notes;
	}


	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getSelected() {
		return selected;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}


	
}
