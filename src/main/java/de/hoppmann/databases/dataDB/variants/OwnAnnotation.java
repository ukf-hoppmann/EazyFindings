package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;

@Entity
public class OwnAnnotation {
	
	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//	
	
	private Integer artifact = 0;
	private Integer causal = 0;
	private String notes = "";
	
	@Id
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumns({
		@JoinColumn(name = "chr", referencedColumnName = "chr"),
		@JoinColumn(name = "start", referencedColumnName = "start"),
		@JoinColumn(name = "end", referencedColumnName = "end"),
		@JoinColumn(name = "ref", referencedColumnName = "ref"),
		@JoinColumn(name = "alt", referencedColumnName = "alt")
	})
	private Annotation annotation;
	
	
	

//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}

	public Integer getArtifact() {
		return artifact;
	}

	public void setArtifact(Integer artifact) {
		this.artifact = artifact;
	}

	public Integer getCausal() {
		return causal;
	}

	public void setCausal(Integer causal) {
		this.causal = causal;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	
//	@OneToOne (mappedBy = "variantId.annotations", cascade = CascadeType.Persist);
//	private
	
	
	
	
	
	
}
