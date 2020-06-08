package de.hoppmann.databases.dataDB.variants;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

import de.hoppmann.databases.dataDB.seqManager.RunInfo;

@Entity
public class PatientAnnotations {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patAnnoId;
	private Integer gtType;
	private Integer gtDepths;
	private String patAnnoNotes;
	
	
	/* 
	 * associate with run table
	 * 	many patient annotations one run 
	 * 
	 * associate with variants table
	 * 	one patient annotation one variant 
	 * 
	 */
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(
			name = "PatientAnnotations_RunInfos",
			joinColumns = {@JoinColumn(referencedColumnName = "patAnnoId")},
			inverseJoinColumns = {@JoinColumn(referencedColumnName = "runInfoId")}
			)
	Set<RunInfo> runInfos = new HashSet<RunInfo>();
	

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "variantId")
	private Variants variant;
	

	
	
	
	public Integer getGtType() {
		return gtType;
	}
	public void setGtType(Integer gtType) {
		this.gtType = gtType;
	}
	public Integer getGtDepths() {
		return gtDepths;
	}
	public void setGtDepths(Integer gtDepths) {
		this.gtDepths = gtDepths;
	}
	public Long getPatAnnoId() {
		return patAnnoId;
	}
	public void setPatAnnoId(Long patAnnoId) {
		this.patAnnoId = patAnnoId;
	}
	public String getPatAnnoNotes() {
		return patAnnoNotes;
	}
	public void setPatAnnoNotes(String patAnnoNotes) {
		this.patAnnoNotes = patAnnoNotes;
	}
	public Set<RunInfo> getRunInfos() {
		return runInfos;
	}
	public void setRunInfos(Set<RunInfo> runInfos) {
		this.runInfos = runInfos;
	}
	public Variants getVariant() {
		return variant;
	}
	public void setVariant(Variants variant) {
		this.variant = variant;
	}
	
	
	
	
	
}
