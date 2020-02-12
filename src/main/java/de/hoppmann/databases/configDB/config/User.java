package de.hoppmann.databases.configDB.config;

import java.util.Arrays;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.sun.istack.NotNull;

/*
 * 
 * @param
 * 
 * 
 * Class holding values from/for the config DB
 * 
 */


@Entity
@Table(name = "user")
public class User {

	
//	private int idCol;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	
	@Column(name = "userName", unique = true)
	@NotNull
	private String userName;
	
	
	
	
	// selected columns 
	private String geneCol;
	private String mafAllCol;
	private String mafNfeCol;
	private String mafAfrCol;
	private String mafSasCol;
	private String mafEasCol;
	private String rsIdCol;
	private String clinVarCol;
	private String splice15Col;
	private String splice45Col;
	private String totSpliceCol;
	private String impactCol;
	private String totPredCol;
	private String predScoreCol;
	private String numberOfDamagingPredCol;
	private String cNomenCol;
	private String pNomenCol;
	private String fileMakerExportListCol;
	private String acmgCol;
	private String arMoiCol;
	private String adMoiCol;
	private String xlrMoiCol;
	private String xldMoiCol;
	
	
	
	// other settings
	private String lastUsedFilePath;
	private String lastSavedFilePath;
	private String zygocityPrefix;
	private String inputFileDelimiter = "\t";
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getGeneCol() {
		return geneCol;
	}
	public void setGeneCol(String geneCol) {
		this.geneCol = geneCol;
	}
	public String getMafAllCol() {
		return mafAllCol;
	}
	public void setMafAllCol(String mafAllCol) {
		this.mafAllCol = mafAllCol;
	}
	public String getMafNfeCol() {
		return mafNfeCol;
	}
	public void setMafNfeCol(String mafNfeCol) {
		this.mafNfeCol = mafNfeCol;
	}
	public String getMafAfrCol() {
		return mafAfrCol;
	}
	public void setMafAfrCol(String mafAfrCol) {
		this.mafAfrCol = mafAfrCol;
	}
	public String getMafSasCol() {
		return mafSasCol;
	}
	public void setMafSasCol(String mafSasCol) {
		this.mafSasCol = mafSasCol;
	}
	public String getMafEasCol() {
		return mafEasCol;
	}
	public void setMafEasCol(String mafEasCol) {
		this.mafEasCol = mafEasCol;
	}
	public String getClinVarCol() {
		return clinVarCol;
	}
	public void setClinVarCol(String clinVarCol) {
		this.clinVarCol = clinVarCol;
	}
	public String getSplice15Col() {
		return splice15Col;
	}
	public void setSplice15Col(String splice15Col) {
		this.splice15Col = splice15Col;
	}
	public String getSplice45Col() {
		return splice45Col;
	}
	public void setSplice45Col(String splice45Col) {
		this.splice45Col = splice45Col;
	}
	public String getTotSpliceCol() {
		return totSpliceCol;
	}
	public void setTotSpliceCol(String totSpliceCol) {
		this.totSpliceCol = totSpliceCol;
	}
	public String getImpactCol() {
		return impactCol;
	}
	public void setImpactCol(String impactCol) {
		this.impactCol = impactCol;
	}
	public String getTotPredCol() {
		return totPredCol;
	}
	public void setTotPredCol(String totPredCol) {
		this.totPredCol = totPredCol;
	}
	public String getPredScoreCol() {
		return predScoreCol;
	}
	public void setPredScoreCol(String predScoreCol) {
		this.predScoreCol = predScoreCol;
	}
	public String getLastUsedFilePath() {
		return lastUsedFilePath;
	}
	public void setLastUsedFilePath(String lastUsedFile) {
		this.lastUsedFilePath = lastUsedFile;
	}
	public String getZygocityPrefix() {
		return zygocityPrefix;
	}
	public void setZygocityPrefix(String zygocityPrefix) {
		this.zygocityPrefix = zygocityPrefix;
	}
	public String getInputFileDelimiter() {
		return inputFileDelimiter;
	}
	public void setInputFileDelimiter(String inputFileDelimiter) {
		this.inputFileDelimiter = inputFileDelimiter;
	}
	public String getLastSavedFilePath() {
		return lastSavedFilePath;
	}
	public void setLastSavedFilePath(String lastSavedFilePath) {
		this.lastSavedFilePath = lastSavedFilePath;
	}
	public String getRsIdCol() {
		return rsIdCol;
	}
	public void setRsIdCol(String rsIdCol) {
		this.rsIdCol = rsIdCol;
	}
	public String getNumberOfDamagingPredCol() {
		return numberOfDamagingPredCol;
	}
	public void setNumberOfDamagingPredCol(String numberOfDamagingPredCol) {
		this.numberOfDamagingPredCol = numberOfDamagingPredCol;
	}
	public String getcNomenCol() {
		return cNomenCol;
	}
	public void setcNomenCol(String cNomenCol) {
		this.cNomenCol = cNomenCol;
	}
	public String getpNomenCol() {
		return pNomenCol;
	}
	public void setpNomenCol(String pNomenCol) {
		this.pNomenCol = pNomenCol;
	}
	public String getFileMakerExportListCol() {
		return fileMakerExportListCol;
	}
	public void setFileMakerExportListCol(String fileMakerExportListCol) {
		this.fileMakerExportListCol = fileMakerExportListCol;
	}
	public List<String> getFileMakerExportListColAsList() {
		return Arrays.asList(fileMakerExportListCol.split(","));
	}
	/**
	 * @return the acmgCol
	 */
	public String getAcmgCol() {
		return acmgCol;
	}
	/**
	 * @param acmgCol the acmgCol to set
	 */
	public void setAcmgCol(String acmgCol) {
		this.acmgCol = acmgCol;
	}
	/**
	 * @return the arMoiCol
	 */
	public String getArMoiCol() {
		return arMoiCol;
	}
	/**
	 * @param arMoiCol the arMoiCol to set
	 */
	public void setArMoiCol(String arMoiCol) {
		this.arMoiCol = arMoiCol;
	}
	/**
	 * @return the adMoiCol
	 */
	public String getAdMoiCol() {
		return adMoiCol;
	}
	/**
	 * @param adMoiCol the adMoiCol to set
	 */
	public void setAdMoiCol(String adMoiCol) {
		this.adMoiCol = adMoiCol;
	}
	/**
	 * @return the xlrMoiCol
	 */
	public String getXlrMoiCol() {
		return xlrMoiCol;
	}
	/**
	 * @param xlrMoiCol the xlrMoiCol to set
	 */
	public void setXlrMoiCol(String xlrMoiCol) {
		this.xlrMoiCol = xlrMoiCol;
	}
	/**
	 * @return the xldMoiCol
	 */
	public String getXldMoiCol() {
		return xldMoiCol;
	}
	/**
	 * @param xldMoiCol the xldMoiCol to set
	 */
	public void setXldMoiCol(String xldMoiCol) {
		this.xldMoiCol = xldMoiCol;
	}
	
	
	
	
	
	
}
