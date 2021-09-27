package de.hoppmann.databases.dataDB.seqManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.clinicalInformation.ClinicalInfo;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.generalOprations.CheckValues;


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
	@Basic private LocalDate dob;
	private String sex;
	private Boolean sequencing = false;
	private Boolean filter = false;
	private Boolean checks = false;
	private Boolean validated = false;
	private Boolean reported = false;
	private Boolean solved = false;
	private Boolean urgent = false;
	private Boolean trio = false;
	@Lob private String notes = "";
	@Lob private String phenotype = "";
	
	
	
	// Report stuff
	private String refDocTitle = "";
	private String refDocName = "";
	private String refDocAddress = "";
	private String refgDocCity = "";
	private String correspondingPhysician = "";
	
	
	
	
	
	/*
	 * associations
	 * 
	 * one patient many runs
	 * 
	 */
	
	@OneToMany(mappedBy = "patientInfo", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<RunInfo> runInfos = new ArrayList<RunInfo>();
	
	@OneToMany (mappedBy = "variantId.patientInfo", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<Variant> variant;
	
	@OneToOne(mappedBy = "patientInfo", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private ClinicalInfo nephroClinicInfo;
	
	
	public PatientInfo() {}
	
	
//	private Boolean checkNull(Boolean bool) {
//		if (bool == null)
//			return false;
//		else
//			return bool;
//	}
	
	
	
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
		return sequencing;
	}

	public void setSequencing(Boolean sequencing) {
		this.sequencing = sequencing;
	}

	public Boolean getFilter() {
		return filter;
	}

	public void setFilter(Boolean filter) {
		this.filter = filter;
	}

	public Boolean getChecks() {
		return checks;
	}

	public void setChecks(Boolean checks) {
		this.checks = checks;
	}

	public Boolean getValidated() {
		return validated;
	}

	public void setValidated(Boolean validated) {
		this.validated = validated;
	}

	public Boolean getReported() {
		return reported;
	}

	public void setReported(Boolean reported) {
		this.reported = reported;
	}

	public Boolean getSolved() {
		return solved;
	}

	public void setSolved(Boolean solved) {
		this.solved = solved;
	}

	public Boolean getUrgent() {
		return urgent;
	}

	public void setUrgent(Boolean urgent) {
		this.urgent = urgent;
	}

	public Boolean getTrio() {
		return CheckValues.checkNull(trio);
	}

	public void setTrio(Boolean trio) {
		this.trio = trio;
	}

	public List<Variant> getVariant() {
		return variant;
	}

	public void setVariant(List<Variant> variant) {
		this.variant = variant;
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

	public String getCorrespondingPhysician() {
		return correspondingPhysician;
	}

	public void setCorrespondingPhysician(String correspondingPhysician) {
		this.correspondingPhysician = correspondingPhysician;
	}

	public String getRefDocName() {
		return refDocName;
	}

	public void setRefDocName(String refDocName) {
		this.refDocName = refDocName;
	}

	public String getRefDocAddress() {
		return refDocAddress;
	}

	public void setRefDocAddress(String refDocAddress) {
		this.refDocAddress = refDocAddress;
	}

	public String getRefgDocCity() {
		return refgDocCity;
	}

	public void setRefgDocCity(String refgDocCity) {
		this.refgDocCity = refgDocCity;
	}

	public ClinicalInfo getNephroClinicInfo() {
		return nephroClinicInfo;
	}

	public void setNephroClinicInfo(ClinicalInfo nephroClinicInfo) {
		this.nephroClinicInfo = nephroClinicInfo;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getRefDocTitle() {
		return refDocTitle;
	}

	public void setRefDocTitle(String refDocTitle) {
		this.refDocTitle = refDocTitle;
	}
	
}
