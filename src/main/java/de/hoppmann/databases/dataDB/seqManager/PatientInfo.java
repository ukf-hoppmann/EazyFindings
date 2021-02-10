package de.hoppmann.databases.dataDB.seqManager;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.variants.Variant;


@Entity
@Table(name = "patientInfo")
public class PatientInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId;
	@Lob private String piz = "";
	@Lob private String fid = "";
	@Lob private String iid = "";
	@Lob private String firstName = "";
	@Lob private String lastName = "";
	private Integer sequencing = 0;
	private Integer filter = 0;
	private Integer checks = 0;
	private Integer validated = 0;
	private Integer reported = 0;
	private Integer solved = 0;
	private Integer urgent = 0;
//	private Boolean sequencing = false;
//	private Boolean filter = false;
//	private Boolean checks = false;
//	private Boolean validated = false;
//	private Boolean reported = false;
//	private Boolean solved = false;
//	private Boolean urgent = false;
	@Lob private String notes = "";
	@Lob private String phenotype = "";
	
	/*
	 * associations
	 * 
	 * one patient many runs
	 * 
	 */
	
	@OneToMany(mappedBy = "patientInfo", cascade = CascadeType.PERSIST)
	private List<RunInfo> runInfos = new ArrayList<RunInfo>();
	
	@OneToMany (mappedBy = "variantId.patientInfo", cascade = CascadeType.PERSIST)
	private List<Variant> variant;
	
	
	
	public PatientInfo() {}
	
	
	
	
	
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

//	public Boolean getSequencing() {
//		return sequencing;
//	}
//
//	public void setSequencing(Boolean sequencing) {
//		this.sequencing = sequencing;
//	}
//
//	public Boolean getFilter() {
//		return filter;
//	}
//
//	public void setFilter(Boolean filter) {
//		this.filter = filter;
//	}
//
//	public Boolean getChecks() {
//		return checks;
//	}
//
//	public void setChecks(Boolean checks) {
//		this.checks = checks;
//	}
//
//	public Boolean getValidated() {
//		return validated;
//	}
//
//	public void setValidated(Boolean validated) {
//		this.validated = validated;
//	}
//
//	public Boolean getReported() {
//		return reported;
//	}
//
//	public void setReported(Boolean reported) {
//		this.reported = reported;
//	}
//
//	public Boolean getSolved() {
//		return solved;
//	}
//
//	public void setSolved(Boolean solved) {
//		this.solved = solved;
//	}
//
//	public Boolean getUrgent() {
//		return urgent;
//	}
//
//	public void setUrgent(Boolean urgent) {
//		this.urgent = urgent;
//	}
//	
//	
//	
//
//	public List<Variant> getVariant() {
//		return variant;
//	}
//
//	public void setVariant(List<Variant> variant) {
//		this.variant = variant;
//	}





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


	public Long getPatientId() {
		return patientId;
	}


	public void setPatientId(Long patienId) {
		this.patientId = patienId;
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


	public String getPiz() {
		return piz;
	}


	public void setPiz(String piz) {
		this.piz = piz;
	}

	public String getPhenotype() {
		return phenotype;
	}

	public void setPhenotype(String phenotype) {
		this.phenotype = phenotype;
	}

	
	
	
	
	
	
	

	
}
