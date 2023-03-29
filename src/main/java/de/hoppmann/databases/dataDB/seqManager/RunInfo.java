package de.hoppmann.databases.dataDB.seqManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.variants.Variant;

@Entity
@Table(name = "runInfo", indexes = {@Index(columnList = "runNumber", name = "runNumberIndex")})
public class RunInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long runInfoId;
	
	@Lob private String sequencer = "NextSeq";
	@Lob private String runNumber = "";
	@Lob private String barcode1 = "";
	@Lob private String barcode1Index = "";
	@Lob private String barcode2 = "";
	@Lob private String barcode2Index = "";
	@Lob private String runChemistry = "TWIST_UDI";
	@Basic
	private LocalDate runDate;
	@Lob private String runNotes = "";
	
	/**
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
	@JoinColumn(name = "patientInfoId", foreignKey = @ForeignKey(name = "Fk_runInfo_patInfo"))
	private PatientInfo patientInfo;
	
	
	@OneToMany(mappedBy = "runInfo", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<FilterInfo> filterInfo = new ArrayList<FilterInfo>(); 

	
	@OneToMany(mappedBy = "variantId.runInfo", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<Variant> variant = new ArrayList<Variant>();
	
	
	public RunInfo() {}
	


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

	public LocalDate getRunDate() {
		return runDate;
	}

	public void setRunDate(LocalDate runDate) {
		this.runDate = runDate;
	}

	public List<Variant> getVariant() {
		return variant;
	}

	public void setVariant(List<Variant> variant) {
		this.variant = variant;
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

	
}
