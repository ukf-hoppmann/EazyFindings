package de.hoppmann.databases.configDB.reportSnipletsDB;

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
import javax.persistence.UniqueConstraint;

import com.sun.istack.NotNull;


@Entity
@Table(name = "geneSniplets")
public class GeneSniplets {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(unique = true)
	private long geneSnipletId;
	
	@NotNull
	@Column(unique = true)
	private String geneName;
	private String geneSniplet;
	private String lastUpdate;
	
	@OneToMany(mappedBy = "geneSniplets", cascade = CascadeType.ALL)
	private List<DiseaseSniplets> diseaseSniplets= new ArrayList<DiseaseSniplets>();

	
	


	public long getGeneSnipletId() {
		return geneSnipletId;
	}

	public void setGeneSnipletId(long geneSnipletId) {
		this.geneSnipletId = geneSnipletId;
	}

	public String getGeneName() {
		return geneName;
	}

	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}

	public String getGeneSniplet() {
		return geneSniplet;
	}

	public void setGeneSniplet(String geneSniplet) {
		this.geneSniplet = geneSniplet;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	
	
	

}
