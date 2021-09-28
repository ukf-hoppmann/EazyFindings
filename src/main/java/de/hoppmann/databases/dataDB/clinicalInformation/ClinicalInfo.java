package de.hoppmann.databases.dataDB.clinicalInformation;

import java.time.LocalDate;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.MapsId;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.generalOprations.CheckValues;

@Entity
@Table(name = "ClinicInfo")

public class ClinicalInfo {
	@Id
	@Column(name = "clinicInfoId")
	private long clinicalInfoId;

	private Double serumCreatinine = null;
	private Integer age = null;
	private String ancestry = "";
	private Double egfr = null;
	private Double proteinUria = null;
	private String proteinUriaCatagory = "";
	private Double serumAlbumin = null;
	private String serumAlbuminCatagory = "";
	private String extraclinical = "";
	private String disease = "";
	private String probe = "";
	@Basic private LocalDate probeEntryDate;
	private String indication = "";

	private Boolean africanAcnicity = null;
	private Boolean hematoria = null;
	private Boolean hyperstension = null;
	@Lob private String notes = "";

	private Boolean responseSterioid = null;
	private Boolean responseOther = null;
	private String responseOtherText = "";
	private String renalBiopsy = "";
	private String renalUltrasound = "";

	@OneToOne
	@JoinColumn(name = "patientInfoId", foreignKey = @ForeignKey(name = "FK_nephroClinInfo_patInfo"))
	@MapsId
	private PatientInfo patientInfo;

	
	public ClinicalInfo() {}
	
	public ClinicalInfo(PatientInfo patientInfo) {
		this.patientInfo = patientInfo;
	}
	
	
	

	public long getClinicalInfoId() {
		return clinicalInfoId;
	}

	public void setClinicalInfoId(long clinicInfoId) {
		this.clinicalInfoId = clinicInfoId;
	}

	public Double getSerumCreatinine() {
		return serumCreatinine;
	}

	public void setSerumCreatinine(Double serumCreatinine) {
		this.serumCreatinine = serumCreatinine;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getAncestry() {
		return ancestry;
	}

	public void setAncestry(String ancestry) {
		this.ancestry = ancestry;
	}

	public Double getEgfr() {
		return egfr;
	}

	public void setEgfr(Double egfr) {
		this.egfr = egfr;
	}

	public Double getProteinUria() {
		return proteinUria;
	}

	public void setProteinUria(Double proteinUria) {
		this.proteinUria = proteinUria;
	}

	public String getProteinUriaCatagory() {
		return proteinUriaCatagory;
	}

	public void setProteinUriaCatagory(String proteinUriaCatagory) {
		this.proteinUriaCatagory = proteinUriaCatagory;
	}

	public String getExtraclinical() {
		return extraclinical;
	}

	public void setExtraclinical(String extraclinical) {
		this.extraclinical = extraclinical;
	}

	public Boolean getAfricanAcnicity() {
		return CheckValues.checkNull(africanAcnicity);
	}

	public void setAfricanAcnicity(Boolean africanAcnicity) {
		this.africanAcnicity = africanAcnicity;
	}

	public Boolean getHematoria() {
		return CheckValues.checkNull(hematoria);
	}

	public void setHematoria(Boolean hematoria) {
		this.hematoria = hematoria;
	}

	public Boolean getHyperstension() {
		return CheckValues.checkNull(hyperstension);
	}

	public void setHyperstension(Boolean hyperstension) {
		this.hyperstension = hyperstension;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getResponseSterioid() {
		return CheckValues.checkNull(responseSterioid);
	}

	public void setResponseSterioid(Boolean responseSterioid) {
		this.responseSterioid = responseSterioid;
	}

	public Boolean getResponseOther() {
		return CheckValues.checkNull(responseOther);
	}

	public void setResponseOther(Boolean responseOther) {
		this.responseOther = responseOther;
	}

	public String getResponseOtherText() {
		return responseOtherText;
	}

	public void setResponseOtherText(String responseOtherText) {
		this.responseOtherText = responseOtherText;
	}

	public String getRenalBiopsy() {
		return renalBiopsy;
	}

	public void setRenalBiopsy(String renalBiopsy) {
		this.renalBiopsy = renalBiopsy;
	}

	public String getRenalUltrasound() {
		return renalUltrasound;
	}

	public void setRenalUltrasound(String renalUltrasound) {
		this.renalUltrasound = renalUltrasound;
	}

	public PatientInfo getPatientInfo() {
		return patientInfo;
	}

	public void setPatientInfo(PatientInfo patientInfo) {
		this.patientInfo = patientInfo;
	}

	public Double getSerumAlbumin() {
		return serumAlbumin;
	}

	public void setSerumAlbumin(Double serumAlbumin) {
		this.serumAlbumin = serumAlbumin;
	}

	public String getSerumAlbuminCatagory() {
		return serumAlbuminCatagory;
	}

	public void setSerumAlbuminCatagory(String serumAlbuminCatagory) {
		this.serumAlbuminCatagory = serumAlbuminCatagory;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public String getProbe() {
		return probe;
	}

	public void setProbe(String probe) {
		this.probe = probe;
	}

	public String getIndication() {
		return indication;
	}

	public void setIndication(String indication) {
		this.indication = indication;
	}

	public LocalDate getProbeEntryDate() {
		return probeEntryDate;
	}

	public void setProbeEntryDate(LocalDate probeEntryDate) {
		this.probeEntryDate = probeEntryDate;
	}

	
	

}
