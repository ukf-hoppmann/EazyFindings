/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import java.util.LinkedList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * @author hoppmann
 *
 */
@Entity(name = "OMIM")
public class OMIM {

	@Id
	private Integer ID;
	private Integer chr;
	private Integer start;
	private Integer end;
	@Column(name = "mimId")
	private Integer omimGeneId;
	@Column(name = "gene")
	private String geneName;
	private String geneAlias;
	private String longGeneName;
	private String mouseGeneSymbolAndId;
	private String phenotypes;
	private String phenoMimId;
	private Integer AR;
	private Integer AD;
	private Integer XLR;
	private Integer XLD;
	
	
	
	
	
	
	
	/**
	 * @return the iD
	 */
	public Integer getID() {
		return ID;
	}
	/**
	 * @param iD the iD to set
	 */
	public void setID(Integer iD) {
		ID = iD;
	}
	/**
	 * @return the chr
	 */
	public Integer getChr() {
		return chr;
	}
	/**
	 * @param chr the chr to set
	 */
	public void setChr(Integer chr) {
		this.chr = chr;
	}
	/**
	 * @return the start
	 */
	public Integer getStart() {
		return start;
	}
	/**
	 * @param start the start to set
	 */
	public void setStart(Integer start) {
		this.start = start;
	}
	/**
	 * @return the end
	 */
	public Integer getEnd() {
		return end;
	}
	/**
	 * @param end the end to set
	 */
	public void setEnd(Integer end) {
		this.end = end;
	}
	/**
	 * @return the mimId
	 */
	public Integer getOmimGeneId() {
		return omimGeneId;
	}
	/**
	 * @param mimId the mimId to set
	 */
	public void setOmimGeneId(Integer mimId) {
		this.omimGeneId = mimId;
	}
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
	 * @return the geneAlias
	 */
	public String getGeneAlias() {
		return geneAlias;
	}
	/**
	 * @param geneAlias the geneAlias to set
	 */
	public void setGeneAlias(String geneAlias) {
		this.geneAlias = geneAlias;
	}
	/**
	 * @return the longGeneName
	 */
	public String getLongGeneName() {
		return longGeneName;
	}
	/**
	 * @param longGeneName the longGeneName to set
	 */
	public void setLongGeneName(String longGeneName) {
		this.longGeneName = longGeneName;
	}
	/**
	 * @return the mouseGeneSymbolAndId
	 */
	public String getMouseGeneSymbolAndId() {
		return mouseGeneSymbolAndId;
	}
	/**
	 * @param mouseGeneSymbolAndId the mouseGeneSymbolAndId to set
	 */
	public void setMouseGeneSymbolAndId(String mouseGeneSymbolAndId) {
		this.mouseGeneSymbolAndId = mouseGeneSymbolAndId;
	}
	/**
	 * @return the phenotypes
	 */
	public String getPhenotypes() {
		return phenotypes;
	}
	/**
	 * @param phenotypes the phenotypes to set
	 */
	public void setPhenotypes(String phenotypes) {
		this.phenotypes = phenotypes;
	}
	/**
	 * @return the phenoMimId
	 */
	public String getPhenoMimId() {
		return phenoMimId;
	}
	/**
	 * @param phenoMimId the phenoMimId to set
	 */
	public void setPhenoMimId(String phenoMimId) {
		this.phenoMimId = phenoMimId;
	}
	/**
	 * @return the aR
	 */
	public Integer getAR() {
		return AR;
	}
	/**
	 * @param aR the aR to set
	 */
	public void setAR(Integer aR) {
		AR = aR;
	}
	/**
	 * @return the aD
	 */
	public Integer getAD() {
		return AD;
	}
	/**
	 * @param aD the aD to set
	 */
	public void setAD(Integer aD) {
		AD = aD;
	}
	/**
	 * @return the xLR
	 */
	public Integer getXLR() {
		return XLR;
	}
	/**
	 * @param xLR the xLR to set
	 */
	public void setXLR(Integer xLR) {
		XLR = xLR;
	}
	/**
	 * @return the xLD
	 */
	public Integer getXLD() {
		return XLD;
	}
	/**
	 * @param xLD the xLD to set
	 */
	public void setXLD(Integer xLD) {
		XLD = xLD;
	}
	
	public String getFullMoi() {
		List<String> fullMoiList = new LinkedList<>();
		if (AD == 1) {fullMoiList.add("AD");}
		if (AR == 1) {fullMoiList.add("AR");}
		if (XLD == 1) {fullMoiList.add("XLD");}
		if (XLR == 1) {fullMoiList.add("XLR");}
		
		return String.join(",", fullMoiList);
		
	}
	
	
	
	
	
	
}
