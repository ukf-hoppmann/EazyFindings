package de.hoppmann.databases.dataDB.laboratory;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class primerGenes {

	@Id
	private String geneName;

	public String getGeneName() {
		return geneName;
	}

	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	
	
	
}
