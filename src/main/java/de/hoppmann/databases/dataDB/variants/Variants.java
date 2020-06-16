package de.hoppmann.databases.dataDB.variants;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;

import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	@EmbeddedId
	private VariantId variantId;
	
	private Integer gtType;
	private Integer gtDepth;
	private String notes;
	

	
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
	
//	@JoinColumn(name = "runInfoId")
	@ManyToOne(fetch = FetchType.LAZY)
	private RunInfo runInfo;
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "annotationId")
	private Annotations annotations;

	
//	@JoinColumns({
//		@JoinColumn(name = "chr", referencedColumnName = "variantId.chr"),
//		@JoinColumn(name = "start", referencedColumnName = "start"),
//		@JoinColumn(name = "end", referencedColumnName = "end"),
//		@JoinColumn(name = "ref", referencedColumnName = "ref"),
//		@JoinColumn(name = "alt", referencedColumnName = "alt")
//})
	
	
//	@ManyToMany
//	@JoinTable(
//			name = "Variants_RunInfos",
//			joinColumns = {@JoinColumn(referencedColumnName = "variantId")},
//			inverseJoinColumns = {@JoinColumn(referencedColumnName = "runInfoId")}
//			)
//	private Set<RunInfo> runInfos = new HashSet<RunInfo>();
//
//	
//	@ManyToMany
//	@JoinTable(
//			name = "Variants_FilterInfo",
//			joinColumns = {@JoinColumn(referencedColumnName = "variantId")},
//			inverseJoinColumns = {@JoinColumn(referencedColumnName = "filterInfoId")}
//			)
//	private Set<FilterInfo> filterInfos = new HashSet<FilterInfo>();
//	
	
	
	
	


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


	
	
}
