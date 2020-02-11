package de.hoppmann.gui.modelsAndData;

public class BillingTableData {
	
	
	
	String geneName;
	String omimGeneId;
	String moi;
	String refSeqId;
	Integer geneLength;
	String multiplyer;
	String disease;
	String diseaseId;
	
	
	
	/**
	 * @return the geneName
	 */
	public String getGeneName() {
		return geneName;
	}
	/**
	 * @param geneName the geneName to set
	 */
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	/**
	 * @return the omimGeneId
	 */
	public String getOmimGeneId() {
		return omimGeneId;
	}
	/**
	 * @param omimGeneId the omimGeneId to set
	 */
	public void setOmimGeneId(String omimGeneId) {
		this.omimGeneId = omimGeneId;
	}
	/**
	 * @return the moi
	 */
	public String getMoi() {
		return moi;
	}
	/**
	 * @param moi the moi to set
	 */
	public void setMoi(String moi) {
		this.moi = moi;
	}
	/**
	 * @return the refSeqId
	 */
	public String getRefSeqId() {
		return refSeqId;
	}
	/**
	 * @param refSeqId the refSeqId to set
	 */
	public void setRefSeqId(String refSeqId) {
		this.refSeqId = refSeqId;
	}
	/**
	 * @return the geneLength
	 */
	public Integer getGeneLength() {
		return geneLength;
	}
	/**
	 * @param geneLength the geneLength to set
	 */
	public void setGeneLength(Integer geneLength) {
		this.geneLength = geneLength;
	}
	/**
	 * @return the multiplyer
	 */
	public String getMultiplyer() {
		multiplyer = Integer.toString(geneLength / 250);
		return multiplyer;
	}
	/**
	 * @param multiplyer the multiplyer to set
	 */
	public void setMultiplyer(String multiplyer) {
		this.multiplyer = multiplyer;
	}
	/**
	 * @return the disease
	 */
	public String getDisease() {
		return disease;
	}
	/**
	 * @param disease the disease to set
	 */
	public void setDisease(String disease) {
		this.disease = disease;
	}
	/**
	 * @return the diseaseId
	 */
	public String getDiseaseId() {
		return diseaseId;
	}
	/**
	 * @param diseaseId the diseaseId to set
	 */
	public void setDiseaseId(String diseaseId) {
		this.diseaseId = diseaseId;
	}
	
	
	
	
	
	
	
	
	
	

}
