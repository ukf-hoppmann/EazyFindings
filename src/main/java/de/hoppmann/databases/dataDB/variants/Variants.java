package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	
	@EmbeddedId
	VariantId variantId;
	
	
	private Integer gtType = 2;
	private Integer gtDepth = -1;
	private String notes = "";
	private Integer selected = 0;

	
	public Variants() {}
	
	
	
	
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

	
	
	private Boolean intToBool (Integer i) {
		if (i != null && i == 1) {
			return true;
		} else {
			return false;
		}
	}

	
	private Integer boolToInt (Boolean b) {
		
		if (b != null && b) {
			return 1;
		} else {
			return 0;
		}
	}

	
	
	
	public String getPatId () {
		
		
		/////////////////// KEINE VARIANT ID /////////////////////
		
		System.out.println(variantId);
		return variantId.getPatientInfo().getFid() + "_" + variantId.getPatientInfo().getIid();
	}
	
	
	
	
	
	public VariantId getVariantId() {
		if (variantId == null) {
			variantId = new VariantId();
		}
		return variantId;
	}

	public void setVariantId(VariantId variantId) {
		this.variantId = variantId;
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

	public String getNotes() {
		return notes;
	}


	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getSelected() {
		return intToBool(selected);
	}

	public void setSelected(Boolean selected) {
		this.selected = boolToInt(selected);
	}


	
	@Embeddable
	public static class VariantId implements Serializable {
		

		private static final long serialVersionUID = -7286365996422036838L;

		
		/*
		 * associate with run table
		 * many variants one run
		 * 
		 * associate with annotation table
		 * many variants one annotation
		 * 
		 * associate with patient annotations
		 * 	one variant one patient annotation
		 */

		@ManyToOne(fetch = FetchType.EAGER, optional = false)
		@JoinColumns({
			@JoinColumn(name = "chr", referencedColumnName = "chr"),
			@JoinColumn(name = "start", referencedColumnName = "start"),
			@JoinColumn(name = "end", referencedColumnName = "end"),
			@JoinColumn(name = "ref", referencedColumnName = "ref"),
			@JoinColumn(name = "alt", referencedColumnName = "alt")
		})
		private Annotations annotations;


		@ManyToOne(fetch = FetchType.EAGER, optional = false)
		@JoinColumn(name = "patientInfoId")
		private PatientInfo patientInfo;
		
		
		@ManyToOne(fetch = FetchType.EAGER, optional = false)
		@JoinColumn(name = "runInfoId")
		private RunInfo runInfo;
		
		
		public VariantId() {}





		public Annotations getAnnotations() {
			return annotations;
		}
		public void setAnnotations(Annotations annotations) {
			this.annotations = annotations;
		}
		public PatientInfo getPatientInfo() {
			return patientInfo;
		}
		public void setPatientInfo(PatientInfo patientInfo) {
			this.patientInfo = patientInfo;
		}
		public RunInfo getRunInfo() {
			return runInfo;
		}
		public void setRunInfo(RunInfo runInfo) {
			this.runInfo = runInfo;
		}

	}
	
	
	
	
	
}
