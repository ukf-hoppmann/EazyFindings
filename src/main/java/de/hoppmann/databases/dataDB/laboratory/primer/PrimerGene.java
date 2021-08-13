package de.hoppmann.databases.dataDB.laboratory.primer;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class PrimerGene {

	@Id
	private String geneName;
	
	@OneToMany(mappedBy = "primerGene", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<PrimerAnnotation> primerAnnotations = new ArrayList<PrimerAnnotation>();
	

	public String getGeneName() {
		return geneName;
	}

	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}

	public List<PrimerAnnotation> getPrimerAnnotations() {
		return primerAnnotations;
	}

	public void setPrimerAnnotations(List<PrimerAnnotation> primerAnnotations) {
		this.primerAnnotations = primerAnnotations;
	}
	
	
	
}
