package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	@EmbeddedId
	private VariantId variantId;
	
	private Integer gtType;
	private Integer gtDepth;
	private String notes = "";
	private Boolean selected;
	private Boolean artifact;
	private Boolean causal;

	
	/*
	 * associate with run table
	 * many variants one run
	 * 
	 * associate with annotation table
	 * one variant one annotation
	 * 
	 * associate with patient annotations
	 * 	one variant one patient annotation
	 */
	

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "runInfoId")
	private RunInfo runInfo;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "annotationsId")
	private Annotations annotations;
	
	
	
//	@JoinColumns({
//		@JoinColumn(name = "chr", referencedColumnName = "variantId.chr"),
//		@JoinColumn(name = "start", referencedColumnName = "start"),
//		@JoinColumn(name = "end", referencedColumnName = "end"),
//		@JoinColumn(name = "ref", referencedColumnName = "ref"),
//		@JoinColumn(name = "alt", referencedColumnName = "alt")
//})
	

	
	

	
	public Variants () {
		if (variantId == null) {
			variantId = new VariantId();
		}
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
		return artifact;
	}

	public void setArtifact(Boolean artifact) {
		this.artifact = artifact;
	}

	public Boolean getCausal() {
		return causal;
	}

	public void setCausal(Boolean causal) {
		this.causal = causal;
	}

	public Integer getGtType() {
		return gtType;
	}


	public void setGtType(Integer gtType) {
		this.gtType = gtType;
	}


	public Integer getGtDepth() {
		return gtDepth;
	}


	public void setGtDepth(Integer gtDepth) {
		this.gtDepth = gtDepth;
	}


	public RunInfo getRunInfo() {
		return runInfo;
	}


	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}


	public Annotations getAnnotations() {
		return annotations;
	}


	public void setAnnotations(Annotations annotations) {
		this.annotations = annotations;
	}


	public VariantId getVariantId() {
		return variantId;
	}


	public void setVariantId(VariantId variantId) {
		this.variantId = variantId;
	}


	public String getNotes() {
		return notes;
	}


	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getSelected() {
		return selected;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}




	@Embeddable
	public static class VariantId implements Serializable{

		
		
		/**
		 * 
		 */
		private static final long serialVersionUID = -3734928631771824706L;
		private String chr;
		private Integer start;
		private Integer end;
		private String ref;
		private String alt;
		
		public VariantId() {}
		
		public VariantId(String chr, Integer start, Integer end, String ref, String alt) {
			this.chr = chr;
			this.start = start;
			this.end = end;
			this.ref = ref;
			this.alt = alt;
		}
		
		

		public Integer getStart() {
			return start;
		}

		public void setStart(Integer start) {
			this.start = start;
		}

		public Integer getEnd() {
			return end;
		}

		public void setEnd(Integer end) {
			this.end = end;
		}

		public String getRef() {
			return ref;
		}

		public void setRef(String ref) {
			this.ref = ref;
		}

		public String getAlt() {
			return alt;
		}

		public void setAlt(String alt) {
			this.alt = alt;
		}

		public String getChr() {
			return chr;
		}

		public void setChr(String chr) {
			this.chr = chr;
		}
		
		
		
}

	
}
