package de.hoppmann.databases.configDB.reportSnipletsDB;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.sun.istack.NotNull;


@Entity
@Table(name = "findingsSnipletsGenes")
public class GeneSniplet {
	
	
	
	@Id
	@NotNull
	@Column(unique = true)
	private String geneName;
	
	@OneToMany(mappedBy = "geneSniplets", cascade = CascadeType.ALL)
	private List<PhenotypeSniplet> diseaseSniplets= new ArrayList<PhenotypeSniplet>();

	
	


	public String getGeneName() {
		return geneName;
	}

	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}

	

}
