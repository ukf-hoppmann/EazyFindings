/**
 * 
 */
package de.hoppmann.databases.dataDB.panels;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.sun.istack.NotNull;


/**
 * @author hoppmann
 *
 */


@Entity
@Table(name = "disease")
public class Disease {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long diseaseId;
	
	@Column(unique = true)
	@NotNull
	private String diseaseName;
	
	@OneToMany(mappedBy = "disease", cascade = CascadeType.ALL)
	private List<Panel> panels= new ArrayList<Panel>();
	
	
	
	
	
	
	
	/**
	 * @return the diseaseName
	 */
	public String getDiseaseName() {
		return diseaseName;
	}

	/**
	 * @param diseaseName the diseaseName to set
	 */
	public void setDiseaseName(String diseaseName) {
		this.diseaseName = diseaseName;
	}


	/**
	 * @return the diseaseId
	 */
	public long getDiseaseId() {
		return diseaseId;
	}

	/**
	 * @param diseaseId the diseaseId to set
	 */
	public void setDiseaseId(long diseaseId) {
		this.diseaseId = diseaseId;
	}
	
	
	
	
	
	
	
	
	
	

}
