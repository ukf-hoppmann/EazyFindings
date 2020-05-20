package de.hoppmann.databases.configDB.seqManager;

import java.sql.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(indexes = {@Index(columnList = "runNumber", name = "runNumberIndex")})
public class RunInfo	 {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long runTableIndex;
	
	private String sequencer;
	private Integer runNumber;
	private String barcode1;
	private String barcode1Field;
	private String barcode2;
	private String barcode2Field;
	private String runChemistry;
	private Date runDate;
	private String runNotes;
	
	@ManyToOne (fetch = FetchType.LAZY)
	private PatientInfo patientInfo;
	
	
	@OneToMany(mappedBy = "runInfo", cascade = CascadeType.ALL)
	private List<FilterInfo> filterInfos; 


	public Long getRunTableIndex() {
		return runTableIndex;
	}


	public void setRunTableIndex(Long runTableIndex) {
		this.runTableIndex = runTableIndex;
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


	public String getBarcode1Field() {
		return barcode1Field;
	}


	public void setBarcode1Field(String barcode1Field) {
		this.barcode1Field = barcode1Field;
	}


	public String getBarcode2() {
		return barcode2;
	}


	public void setBarcode2(String barcode2) {
		this.barcode2 = barcode2;
	}


	public String getBarcode2Field() {
		return barcode2Field;
	}


	public void setBarcode2Field(String barcode2Field) {
		this.barcode2Field = barcode2Field;
	}


	public String getRunChemistry() {
		return runChemistry;
	}


	public void setRunChemistry(String runChemistry) {
		this.runChemistry = runChemistry;
	}


	public Date getRunDate() {
		return runDate;
	}


	public void setRunDate(Date runDate) {
		this.runDate = runDate;
	}


	public String getRunNotes() {
		return runNotes;
	}


	public void setRunNotes(String runNotes) {
		this.runNotes = runNotes;
	}

	public Integer getRunNumber() {
		return runNumber;
	}


	public void setRunNumber(Integer runNumber) {
		this.runNumber = runNumber;
	}


	public PatientInfo getPatientInfo() {
		return patientInfo;
	}


	public void setPatientInfo(PatientInfo patientInfo) {
		this.patientInfo = patientInfo;
	}


	public List<FilterInfo> getFilterInfos() {
		return filterInfos;
	}


	public void setFilterInfos(List<FilterInfo> filterInfos) {
		this.filterInfos = filterInfos;
	}

	
	
	
	
	
	
	
	
	
	
}
