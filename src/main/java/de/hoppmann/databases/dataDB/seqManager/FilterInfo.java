package de.hoppmann.databases.dataDB.seqManager;

import java.time.LocalDate;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "filterInfo")
public class FilterInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long filterInfoId;
	
	@Lob private String panelName = "";
	@Lob private String referral = "";
	@Basic private LocalDate referralDate;
	@Basic private LocalDate validationDate;
	@Basic private LocalDate reportDate;
	@Lob private String editorName = "";
	@Lob private String filterNotes = "";
	private Boolean billed = false;
	

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "runInfoId", foreignKey = @ForeignKey(name = "Fk_filterInfo_runInfo"))
	private RunInfo runInfo;
	
	
	
	
	
	public FilterInfo() {}



	public Long getFilterInfoId() {
		return filterInfoId;
	}

	public void setFilterInfoId(Long filterInfoId) {
		this.filterInfoId = filterInfoId;
	}

	public String getPanelName() {
		return panelName;
	}

	public void setPanelName(String panelName) {
		this.panelName = panelName;
	}

	public String getReferral() {
		return referral;
	}

	public void setReferral(String referral) {
		this.referral = referral;
	}

	public LocalDate getReferralDate() {
		return referralDate;
	}

	public void setReferralDate(LocalDate referralDate) {
		this.referralDate = referralDate;
	}

	public LocalDate getValidationDate() {
		return validationDate;
	}

	public void setValidationDate(LocalDate validationDate) {
		this.validationDate = validationDate;
	}

	public LocalDate getReportDate() {
		return reportDate;
	}

	public void setReportDate(LocalDate reportDate) {
		this.reportDate = reportDate;
	}

	public String getEditorName() {
		return editorName;
	}

	public void setEditorName(String editorName) {
		this.editorName = editorName;
	}

	public String getFilterNotes() {
		return filterNotes;
	}

	public void setFilterNotes(String filterNotes) {
		this.filterNotes = filterNotes;
	}

	public RunInfo getRunInfo() {
		return runInfo;
	}

	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}
	public Boolean getBilled() {
		return billed;
	}
	public void setBilled(Boolean billed) {
		this.billed = billed;
	}
	public boolean wasValidated() {
		
		if (validationDate != null) {
			return true;
		} else {
			return false; 
		}
	}
	
	public boolean wasReported() {
		if (reportDate != null) {
			return true;
		} else {
			return false;
		}
	}
	

	
	
	
	
}
