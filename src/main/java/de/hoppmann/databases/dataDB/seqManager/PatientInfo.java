package de.hoppmann.databases.dataDB.seqManager;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.sun.istack.NotNull;

import de.hoppmann.databases.dataDB.variants.Variants;


@Entity
public class PatientInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patienId;
	@NotNull
	private String fid;
	@NotNull
	private String iid;
	private String firstName;
	private String lastName;
	private Integer sequencing;
	private Integer filter;
	private Integer checks;
	private Integer validated;
	private Integer reported;
	private Integer solved;
	private Integer urgent;
	private String notes;
	
	/*
	 * associations
	 * 
	 * one partient many runs
	 * 
	 * one patient many variants
	 */
	
	@OneToMany(mappedBy = "patientInfo", cascade = CascadeType.ALL)
	private List<RunInfo> runInfos = new ArrayList<RunInfo>();
	
	@OneToMany(mappedBy = "variants")
	private List<Variants> variants = new ArrayList<Variants>();
	
	
	
	
	private Boolean intToBool (Integer i) {
		if (i != null && i == 1) {
			return true;
		} else {
			return false;
		}
	}

	
	private Integer boolToInt (Boolean b) {
		
		if (b != null && b) {
			return 1;
		} else {
			return 0;
		}
	}
	
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName.toUpperCase();
	}

	public Boolean getSequencing() {
		return intToBool(sequencing);
	}

	public void setSequencing(Boolean sequencing) {
		this.sequencing = boolToInt(sequencing);
	}

	public Boolean getFilter() {
		return intToBool(filter);
	}

	public void setFilter(Boolean filter) {
		this.filter = boolToInt(filter);
	}

	public Boolean getChecks() {
		return intToBool(checks);
	}

	public void setChecks(Boolean checks) {
		this.checks = boolToInt(checks);
	}

	public Boolean getReported() {
		return intToBool(reported);
	}

	public void setReported(Boolean reported) {
		this.reported = boolToInt(reported);
	}

	public Boolean getSolved() {
		return intToBool(solved);
	}

	public void setSolved(Boolean solved) {
		this.solved = boolToInt(solved);
	}
	public Boolean getValidated() {
		return intToBool(validated);
	}
	public void setValidated(Boolean validated) {
		this.validated = boolToInt(validated);
	}
	public Boolean getUrgent() {
		return intToBool(urgent);
	}

	public void setUrgent(Boolean urgent) {
		this.urgent = boolToInt(urgent);
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	public List<RunInfo> getRunInfos() {
		return runInfos;
	}

	public void setRunInfos(List<RunInfo> runInfos) {
		this.runInfos = runInfos;
	}


	public Long getPatienId() {
		return patienId;
	}


	public void setPatienId(Long patienId) {
		this.patienId = patienId;
	}


	public String getFid() {
		return fid;
	}


	public void setFid(String fid) {
		this.fid = fid;
	}


	public String getIid() {
		return iid;
	}


	public void setIid(String iid) {
		this.iid = iid;
	}

	
	
	
	
	

	
}
