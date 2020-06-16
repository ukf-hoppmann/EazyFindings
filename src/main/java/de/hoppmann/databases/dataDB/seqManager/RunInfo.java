package de.hoppmann.databases.dataDB.seqManager;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.variants.PatientAnnotations;
import de.hoppmann.databases.dataDB.variants.Variants;

@Entity
@Table(indexes = {@Index(columnList = "runNumber", name = "runNumberIndex")})
public class RunInfo	 {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long runInfoId;
	
	private String sequencer;
	private String runNumber;
	private String barcode1;
	private String barcode1Index;
	private String barcode2;
	private String barcode2Index;
	private String runChemistry;
	private String runDate;
	private String runNotes;
	
	/*
	 * associations
	 * 
	 * many runInfos one patient info
	 * 
	 * one runInfo many filterInfos
	 * 
	 * many runInfos many variants
	 * 
	 * many runInfos many patientAnnotations
	 */
	
	@ManyToOne (fetch = FetchType.LAZY)
	@JoinColumn(name = "patientInfoId")
	private PatientInfo patientInfo;
	
	
	@OneToMany(mappedBy = "filterInfoId", cascade = CascadeType.ALL)
	private List<FilterInfo> filterInfo; 

	
	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "runInfos")
	private Set<Variants> variants = new HashSet<Variants>();
	
	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "runInfos")
	private Set<PatientAnnotations> patientAnnotations = new HashSet<PatientAnnotations>();
	
	
	


	public Long getRunInfoId() {
		return runInfoId;
	}


	public void setRunInfoId(Long runInfoId) {
		this.runInfoId = runInfoId;
	}


	public String getSequencer() {
		return sequencer;
	}


	public void setSequencer(String sequencer) {
		this.sequencer = sequencer;
	}

	public String getBarcode1() {
		return barcode1;
	}


	public void setBarcode1(String barcode1) {
		this.barcode1 = barcode1;
	}


	public String getBarcode2() {
		return barcode2;
	}


	public void setBarcode2(String barcode2) {
		this.barcode2 = barcode2;
	}


	public String getBarcode1Index() {
		return barcode1Index;
	}


	public void setBarcode1Index(String barcode1Index) {
		this.barcode1Index = barcode1Index;
	}


	public String getBarcode2Index() {
		return barcode2Index;
	}


	public void setBarcode2Index(String barcode2Index) {
		this.barcode2Index = barcode2Index;
	}


	public String getRunChemistry() {
		return runChemistry;
	}


	public void setRunChemistry(String runChemistry) {
		this.runChemistry = runChemistry;
	}


	public String getRunDate() {
		return runDate;
	}


	public void setRunDate(String runDate) {
		this.runDate = runDate;
	}


	public String getRunNotes() {
		return runNotes;
	}


	public void setRunNotes(String runNotes) {
		this.runNotes = runNotes;
	}

	public String getRunNumber() {
		return runNumber;
	}

	public void setRunNumber(String runNumber) {
		this.runNumber = runNumber;
	}


	public PatientInfo getPatientInfo() {
		return patientInfo;
	}


	public void setPatientInfo(PatientInfo patientInfo) {
		this.patientInfo = patientInfo;
	}


	public List<FilterInfo> getFilterInfo() {
		return filterInfo;
	}


	public void setFilterInfo(List<FilterInfo> filterInfo) {
		this.filterInfo = filterInfo;
	}


	public Set<Variants> getVariants() {
		return variants;
	}


	public void setVariants(Set<Variants> variants) {
		this.variants = variants;
	}


	public Set<PatientAnnotations> getPatientAnnotations() {
		return patientAnnotations;
	}


	public void setPatientAnnotations(Set<PatientAnnotations> patientAnnotations) {
		this.patientAnnotations = patientAnnotations;
	}

	
	
	
	
	
	
	
	
	
	
	
}
