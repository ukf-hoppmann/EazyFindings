/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author hoppmann
 *
 */
@Entity
@Table(name = "CCDS_hg19")
public class CCDS {

	
	@Id
	private int id;
	@Column(name = "gene")
	private String geneName;
	private String ccds_id;
	private Integer cds_length;
	private String cds_locations;
	
	
	
	
	
	
	
	
	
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
	 * @return the ccds_id
	 */
	public String getCcds_id() {
		return ccds_id;
	}
	/**
	 * @param ccds_id the ccds_id to set
	 */
	public void setCcds_id(String ccds_id) {
		this.ccds_id = ccds_id;
	}
	/**
	 * @return the cds_length
	 */
	public Integer getCds_length() {
		return cds_length;
	}
	/**
	 * @param cds_length the cds_length to set
	 */
	public void setCds_length(Integer cds_length) {
		this.cds_length = cds_length;
	}
	/**
	 * @return the cds_locations
	 */
	public String getCds_locations() {
		return cds_locations;
	}
	/**
	 * @param cds_locations the cds_locations to set
	 */
	public void setCds_locations(String cds_locations) {
		this.cds_locations = cds_locations;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
