package de.hoppmann.databases.configDB.seqManager;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class FilterInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long filterId;
	
	private String referral;
	private Date referralDate;
	private Date validationDate;
	private Date reportDate;
	private String editorName;
	private String filterNotes;
	private Integer billed;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "runInfo_id")
	private RunInfo runInfo;


	public String getReferral() {
		return referral;
	}

	public void setReferral(String referral) {
		this.referral = referral;
	}

	public Date getReferralDate() {
		return referralDate;
	}

	public void setReferralDate(Date referralDate) {
		this.referralDate = referralDate;
	}

	public Date getValidationDate() {
		return validationDate;
	}

	public void setValidationDate(Date validationDate) {
		this.validationDate = validationDate;
	}

	public Date getReportDate() {
		return reportDate;
	}

	public void setReportDate(Date reportDate) {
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

	public Integer getBilled() {
		return billed;
	}

	public void setBilled(Integer billed) {
		this.billed = billed;
	}

	public Long getFilterId() {
		return filterId;
	}

	public void setFilterId(Long filterId) {
		this.filterId = filterId;
	}

	public RunInfo getRunInfo() {
		return runInfo;
	}

	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}


	
	
	
	
	
	
	
	
}
