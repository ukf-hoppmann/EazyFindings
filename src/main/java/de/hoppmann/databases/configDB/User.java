package de.hoppmann.databases.configDB;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/*
 * 
 * @param
 * 
 * 
 * Class holding values from/for the config DB
 * 
 */


@Entity
public class User {

	
//	private int idCol;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int idCol;
	private String userNameCol;
	private String geneCol;
	private String mafAllCol;
	private String mafNfeCol;
	private String mafAfrCol;
	private String mafSasCol;
	private String mafEasCol;
	private String zygocityCol;
	private String clinVarCol;
	private String splice15Col;
	private String splice45Col;
	private String totSpliceCol;
	private String impactCol;
	private String totPredCol;
	private String predScoreCol;
	
	
	
	
	
	
	public int getIdCol() {
		return idCol;
	}
	public void setIdCol(int idCol) {
		this.idCol = idCol;
	}
	public String getUserNameCol() {
		return userNameCol;
	}
	public void setUserNameCol(String userNameCol) {
		this.userNameCol = userNameCol;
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
	public String getZygocityCol() {
		return zygocityCol;
	}
	public void setZygocityCol(String zygocityCol) {
		this.zygocityCol = zygocityCol;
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
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
