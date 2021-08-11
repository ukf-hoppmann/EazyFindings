package de.hoppmann.databases.dataDB.laboratory;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class PrimerGene {

	@Id
	private String geneName;
	
	@OneToMany(mappedBy = "primerGene")
	private List<PrimerAnnotation> primerAnnos = new ArrayList<PrimerAnnotation>();
	

	public String getGeneName() {
		return geneName;
	}

	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	
	
	
}
