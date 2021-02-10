package de.hoppmann.databases.dataDB.seqManager;

import javax.persistence.Entity;
import javax.persistence.FetchType;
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
	@Lob private String referralDate = "";
	@Lob private String validationDate = "";
	@Lob private String reportDate = "";
	@Lob private String editorName = "";
	@Lob private String filterNotes = "";
	private Integer billed = 0;
	

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "runInfoId")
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

	public String getReferralDate() {
		return referralDate;
	}

	public void setReferralDate(String referralDate) {
		this.referralDate = referralDate;
	}

	public String getValidationDate() {
		return validationDate;
	}

	public void setValidationDate(String validationDate) {
		this.validationDate = validationDate;
	}

	public String getReportDate() {
		return reportDate;
	}

	public void setReportDate(String reportDate) {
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

	public boolean getBilled() {
		if (billed != null && billed == 1) {
			return true;
		} else {
			return false;
		}
	}

	public void setBilled(Boolean billed) {
		if (billed == true) {
			this.billed = 1;
		} else {
			this.billed = 0;
		}
	}

	public boolean wasValidated() {
		if (validationDate != null && !validationDate.equals("") ) {
			return true;
		} else {
			return false; 
		}
	}
	
	public boolean wasReported() {
		if (reportDate != null && ! reportDate.equals("")) {
			return true;
		} else {
			return false;
		}
	}
	

	
	
	
	
}
