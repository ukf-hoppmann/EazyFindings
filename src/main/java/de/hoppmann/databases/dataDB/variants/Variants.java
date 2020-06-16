package de.hoppmann.databases.dataDB.variants;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import de.hoppmann.databases.dataDB.seqManager.FilterInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class Variants {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long variantId;
	
	private Integer start;
	private Integer end;
	private Integer chr;
	private String ref;
	private String alt;

	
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
	
	@ManyToMany
	@JoinTable(
			name = "Variants_RunInfos",
			joinColumns = {@JoinColumn(referencedColumnName = "variantId")},
			inverseJoinColumns = {@JoinColumn(referencedColumnName = "runInfoId")}
			)
	private Set<RunInfo> runInfos = new HashSet<RunInfo>();

	
	@ManyToMany
	@JoinTable(
			name = "Variants_FilterInfo",
			joinColumns = {@JoinColumn(referencedColumnName = "variantId")},
			inverseJoinColumns = {@JoinColumn(referencedColumnName = "filterInfoId")}
			)
	private Set<FilterInfo> filterInfos = new HashSet<FilterInfo>();
	
	
	@OneToOne(mappedBy = "variant")
	private Annotations annotations;
	
	@OneToMany(mappedBy = "")
	private List<PatientAnnotations> patAnno = new ArrayList<PatientAnnotations>();

	
	
	public Integer getStart() {
		return start;
	}
	public Long getVariantId() {
		return variantId;
	}
	public void setVariantId(Long variantId) {
		this.variantId = variantId;
	}
	public Set<RunInfo> getRunInfos() {
		return runInfos;
	}
	public void setRunInfos(Set<RunInfo> runInfos) {
		this.runInfos = runInfos;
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
	public Integer getChr() {
		return chr;
	}
	public void setChr(Integer chr) {
		this.chr = chr;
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
	public Integer getChr() {
		return chr;
	}
	public void setChr(Integer chr) {
		this.chr = chr;
	}
	
	
	
	
	
}
