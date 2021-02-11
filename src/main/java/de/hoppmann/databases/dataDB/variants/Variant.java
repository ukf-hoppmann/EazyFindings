package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;

import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
@Table(name = "variant")
public class Variant {


	@EmbeddedId
	VariantId variantId;


	private Integer gtType = 2;
	private Integer gtDepth = -1;
	private String notes = "";
	private Integer selected = 0;


	public Variant() {}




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




	public String getGtString () {

		String ref = variantId.getAnnotation().getAnnotationId().getRef();
		String alt = variantId.getAnnotation().getAnnotationId().getAlt();

		String gtsString = "";
		if (gtType == 0 | gtType == 2) {
			gtsString = ref + "/" + ref;
		} else if (gtType == 1) {
			gtsString = ref + "/" + alt;
		} else if (gtType == 3) {
			gtsString = alt + "/" + alt;
		}

		return gtsString;
	}






	public String getPatId () {
		if (variantId != null) { 
			return variantId.getPatientInfo().getFid() + "_" + variantId.getPatientInfo().getIid();
		} else {
			return null;
		}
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
	@Table (name = "variantId", indexes = {
			@Index(columnList = "annotation, patientInfo, runInfo", name = "variantIdIdx"),
			@Index(columnList = "patientInfo", name = "patInfoIdx"),
			@Index(columnList = "runInfo", name = "runInfoIdx"),
			@Index(columnList = "annotation", name = "annotationIdx")
			})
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

		@ManyToOne(fetch = FetchType.LAZY, optional = false)
		@JoinColumns({
			@JoinColumn(name = "chr", referencedColumnName = "chr"),
			@JoinColumn(name = "start", referencedColumnName = "start"),
			@JoinColumn(name = "end", referencedColumnName = "end"),
			@JoinColumn(name = "ref", referencedColumnName = "ref"),
			@JoinColumn(name = "alt", referencedColumnName = "alt"), 
		})
		private Annotation annotation;


		@ManyToOne(fetch = FetchType.LAZY, optional = false)
		@JoinColumn(name = "patientInfoId")
		private PatientInfo patientInfo;


		@ManyToOne(fetch = FetchType.LAZY, optional = false)
		@JoinColumn(name = "runInfoId")
		private RunInfo runInfo;


		public VariantId() {}





		public Annotation getAnnotation() {
			return annotation;
		}
		public void setAnnotation(Annotation annotation) {
			this.annotation = annotation;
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
