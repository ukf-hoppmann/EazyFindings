package de.hoppmann.databases.geneInfoDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class HPO {

	@Id
	@Column(name = "ID")
	int id;
	
	private String hpoTerm;
	private String geneName;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getHpoTerm() {
		return hpoTerm;
	}
	public void setHpoTerm(String hpoTerm) {
		this.hpoTerm = hpoTerm;
	}
	public String getGeneName() {
		return geneName;
	}
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	
	
	
	
}
