package de.hoppmann.databases.dataDB.clinicalInformation;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;

@Entity
@Table(
		name = "nephroClinicInfo"
)

public class NephroClinicInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "clinicInfoId")
	private long clinicInfoId;
	
	private double serumCreatinine;
	private int age;
	private String sex = "";
	private String ancestry = "";
	private double egfr;
	private double proteinUria;
	private String proteinUriaCatagory = "";
	private String extraclinical = "";
	
	private Boolean africanAcnicity;
	private Boolean hematoria;
	private Boolean hyperstension;
	@Lob
	private String notes = "";
	
	private Boolean responseSterioid;
	private Boolean responseOther;
	private String responseOtherText = "";
	private String renalBiopsy = "";
	
	
	@OneToOne 
	@JoinColumn(name = "patientInfoId", foreignKey = @ForeignKey(name = "Fk_nephroClinInfoId_patId"))
	private PatientInfo patientInfo;


	
	
	private Boolean checkNull (Boolean bool) {
		bool = bool == null ? false : bool;
		return bool;
	}




	public long getClinicInfoId() {
		return clinicInfoId;
	}

	public void setClinicInfoId(long clinicInfoId) {
		this.clinicInfoId = clinicInfoId;
	}

	public double getSerumCreatinine() {
		return serumCreatinine;
	}

	public void setSerumCreatinine(double serumCreatinine) {
		this.serumCreatinine = serumCreatinine;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getAncestry() {
		return ancestry;
	}

	public void setAncestry(String ancestry) {
		this.ancestry = ancestry;
	}

	public double getEgfr() {
		return egfr;
	}

	public void setEgfr(double egfr) {
		this.egfr = egfr;
	}

	public double getProteinUria() {
		return proteinUria;
	}

	public void setProteinUria(double proteinUria) {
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
		return checkNull(africanAcnicity);
	}

	public void setAfricanAcnicity(Boolean africanAcnicity) {
		this.africanAcnicity = africanAcnicity;
	}

	public Boolean getHematoria() {
		return checkNull(hematoria);
	}

	public void setHematoria(Boolean hematoria) {
		this.hematoria = hematoria;
	}

	public Boolean getHyperstension() {
		return checkNull(hyperstension);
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
		return checkNull(responseSterioid);
	}

	public void setResponseSterioid(Boolean responseSterioid) {
		this.responseSterioid = responseSterioid;
	}

	public Boolean getResponseOther() {
		return checkNull(responseOther);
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

//	public PatientInfo getPatientInfo() {
//		return patientInfo;
//	}
//
//	public void setPatientInfo(PatientInfo patientInfo) {
//		this.patientInfo = patientInfo;
//	}

}
