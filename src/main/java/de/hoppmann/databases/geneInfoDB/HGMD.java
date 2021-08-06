/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * @author hoppmann
 *
 */
@Entity(name = "HGMD")
public class HGMD {

	@Id
	private int id; 
	
	@Column(name = "gene")
	private String geneName;
	private String HGMD_accession;
	private String HGMD_codon_change;
	private String HGMD_amino_acid_change;
	private String cNomen;
	private String pNomen;
	private String Variant_Class;
	private String Reported_phenotype; 
	private String Reference;
	private String chr;
	
	@Column(name = "hg38")
	private Integer hg38Position;
	
	@Column(name = "hg19")
	private Integer hg19Position;
	
	
	
	
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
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
	 * @return the hGMD_accession
	 */
	public String getHGMD_accession() {
		return HGMD_accession;
	}
	/**
	 * @param hGMD_accession the hGMD_accession to set
	 */
	public void setHGMD_accession(String hGMD_accession) {
		HGMD_accession = hGMD_accession;
	}
	/**
	 * @return the hGMD_codon_change
	 */
	public String getHGMD_codon_change() {
		return HGMD_codon_change;
	}
	/**
	 * @param hGMD_codon_change the hGMD_codon_change to set
	 */
	public void setHGMD_codon_change(String hGMD_codon_change) {
		HGMD_codon_change = hGMD_codon_change;
	}
	/**
	 * @return the hGMD_amino_acid_change
	 */
	public String getHGMD_amino_acid_change() {
		return HGMD_amino_acid_change;
	}
	/**
	 * @param hGMD_amino_acid_change the hGMD_amino_acid_change to set
	 */
	public void setHGMD_amino_acid_change(String hGMD_amino_acid_change) {
		HGMD_amino_acid_change = hGMD_amino_acid_change;
	}
	/**
	 * @return the cNomen
	 */
	public String getcNomen() {
		return cNomen;
	}
	/**
	 * @param cNomen the cNomen to set
	 */
	public void setcNomen(String cNomen) {
		this.cNomen = cNomen;
	}
	/**
	 * @return the pNomen
	 */
	public String getpNomen() {
		return pNomen;
	}
	/**
	 * @param pNomen the pNomen to set
	 */
	public void setpNomen(String pNomen) {
		this.pNomen = pNomen;
	}
	/**
	 * @return the variant_Class
	 */
	public String getVariant_Class() {
		return Variant_Class;
	}
	/**
	 * @param variant_Class the variant_Class to set
	 */
	public void setVariant_Class(String variant_Class) {
		Variant_Class = variant_Class;
	}
	/**
	 * @return the ported_phenotype
	 */
	public String getReported_phenotype() {
		return Reported_phenotype;
	}
	/**
	 * @param ported_phenotype the ported_phenotype to set
	 */
	public void setPorted_phenotype(String ported_phenotype) {
		this.Reported_phenotype = ported_phenotype;
	}
	/**
	 * @return the reference
	 */
	public String getReference() {
		return Reference;
	}
	/**
	 * @param reference the reference to set
	 */
	public void setReference(String reference) {
		Reference = reference;
	}
	/**
	 * @return the chr
	 */
	public String getChr() {
		return chr;
	}
	/**
	 * @param chr the chr to set
	 */
	public void setChr(String chr) {
		this.chr = chr;
	}
	/**
	 * @return the hg38Position
	 */
	public int getHg38Position() {
		return hg38Position;
	}
	/**
	 * @param hg38Position the hg38Position to set
	 */
	public void setHg38Position(int hg38Position) {
		this.hg38Position = hg38Position;
	}
	/**
	 * @return the hg19Position
	 */
	public int getHg19Position() {
		return hg19Position;
	}
	/**
	 * @param hg19Position the hg19Position to set
	 */
	public void setHg19Position(int hg19Position) {
		this.hg19Position = hg19Position;
	} 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
