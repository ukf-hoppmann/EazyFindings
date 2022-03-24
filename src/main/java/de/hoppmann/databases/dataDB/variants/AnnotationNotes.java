package de.hoppmann.databases.dataDB.variants;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.Lob;
import javax.persistence.MapsId;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "annotationNotes")
public class AnnotationNotes {

	@EmbeddedId 
	AnnotationId annotationId;

	private Boolean artifact = false;
	private Boolean causal = false;
	@Lob
	private String notes = "";

	@MapsId
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumns({
		@JoinColumn(name = "chr", referencedColumnName = "chr"),
		@JoinColumn(name = "start", referencedColumnName = "start"),
		@JoinColumn(name = "stop", referencedColumnName = "stop"),
		@JoinColumn(name = "ref", referencedColumnName = "ref"),
		@JoinColumn(name = "alt", referencedColumnName = "alt")
	})
	private Annotation annotation;


	public AnnotationNotes() {
	}

	public AnnotationNotes(Annotation annotation) {
		this.annotation = annotation;
	}
	
	
	
	
	private boolean checkForNotes() {
		if (notes.isEmpty() || notes.equals("")) {
			return false;
		} else {
			return true;
		}

	}

	public Boolean hasNotes() {
		return checkForNotes();
	}


	public Boolean getArtifact() {
		return (artifact);
	}

	public void setArtifact(Boolean artifact) {
		this.artifact = (artifact);
	}

	public Boolean getCausal() {
		return (causal);
	}

	public void setCausal(Boolean causal) {
		this.causal = (causal);
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public AnnotationId getAnnotationId() {
		return annotationId;
	}

	public void setAnnotationId(AnnotationId annotationId) {
		this.annotationId = annotationId;
	}

	public Annotation getAnnotation() {
		return annotation;
	}

	public void setAnnotation(Annotation annotation) {
		this.annotation = annotation;
	}



}
