package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.OneToMany;

@Entity
public class Annotations {

	
	
	@EmbeddedId
	private AnnotationId annotationId;
	
	/*
	 * associate with variants table
	 * 	one variant one annotation
	 */
	
	
	@OneToMany (mappedBy = "variantId.annotations", cascade = CascadeType.PERSIST)
	private List<Variants> variants;
	
	
	
	private Integer artifact = 0;
	private Integer causal = 0;
	private String notes = "";

	
	private String geneName = "";
	private String acmg = "";
	private String acmgEvidence = "";
	private String gNomen = "";
	private String cNomen = "";
	private String pNomen = "";
	private String rsId = "";
	private String clinVarSIgnificance = "";
	private String clinVarPhenotypes = "";
	private String impactSeverity = "";
	private String impact = "";
	private String varType = "";
	private String codingEffect = "";
	private String exon = "";
	private String intron = "";
	private String transcriptLength = "";
	private String localSpliceEffect = "";
	private String isConserved = "";
	private String pubmedId = "";
	private String rmsk = "";
	private String refSeqId = "";
	
	
	//// variant impact prediction scores
	private Double percentDamagingPredictions;
	private Integer totalVariantPredictions;
	private Integer damagingVariantsPredictions;
	
	private Double siftScore;
	private String siftPred = "";
	private Double polyPhenScore;
	private String polyPhenPred = "";
	private Double fathmmScore;
	private String fathmmPred = "";
	private Double metaLrScore;
	private String metaLrPred = "";
	private Double metaSvmScore;
	private String metaSvmPred = "";
	private Double revelScore;
	private String revelPred = "";
	private Double caddScaledScore;
	private String caddPred = "";
	
	//// Splice side prediction scores
	private Double wtMaxEntScore;
	private Double varMaxEntScore;
	private Double wtNnsScore;
	private Double varNnsScore;
	private Double wtGsScore;
	private Double varGsScore;
	private Double wtSsfScore;
	private Double varSsfScore;
	private Integer allSSPredictions;
	private Integer ssPred15;
	private Integer ssPred45;
	private Double ssPred15Dec;
	private Double ssPred45Dec;
	
	//// alleleFrequencies
	private Double gnomadAltFreqAll;
	private Double gnomadAltFreqNfe;
	private Double gnomadAltFreqAfr;
	private Double gnomadAltFreqEas;
	private Double gnomadAltFreqSas;
	
	private Double exacAll;
	private Double exacAfr;
	private Double exacEas;
	private Double exacNfe;
	private Double exacSas;
	
	
	public Annotations() {}
	
	
	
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

	
	
	
	
//	public Double getSsPred15Dec() {
//		return ssPred15 / (double) allSSPredictions; 
//	}
//	
//	
//	public Double getSsPred45Dec() {
//		return ssPred45 / (double) allSSPredictions;
//	}
	
	
	
	public AnnotationId getAnnotationId() {
		if (annotationId == null) {
			annotationId = new AnnotationId();
		}
		return annotationId;
	}
	public void setAnnotationId(AnnotationId annotationId) {
		this.annotationId = annotationId;
	}
	
	public String getAnnotationIdAsString () {
		
		String annoIdString = annotationId.getChr() + "_" + annotationId.getStart() + "_" + 
				annotationId.getEnd() + "_" + annotationId.getRef() + "_" + annotationId.getAlt();
		
		return annoIdString;
	}

	
	
	
	
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public Boolean getArtifact() {
		return intToBool(artifact);
	}
	public void setArtifact(Boolean artifact) {
		this.artifact = boolToInt(artifact);
	}
	public Boolean getCausal() {
		return intToBool(causal);
	}
	public void setCausal(Boolean causal) {
		this.causal = boolToInt(causal);
	}
	public String getSiftPred() {
		return siftPred;
	}
	public Double getSsPred15Dec() {
		return ssPred15Dec;
	}
	public void setSsPred15Dec(Double ssPred15Dec) {
		this.ssPred15Dec = ssPred15Dec;
	}
	public Double getSsPred45Dec() {
		return ssPred45Dec;
	}
	public void setSsPred45Dec(Double ssPred45Dec) {
		this.ssPred45Dec = ssPred45Dec;
	}
	public void setSiftPred(String siftPred) {
		this.siftPred = siftPred;
	}
	public String getPolyPhenPred() {
		return polyPhenPred;
	}
	public void setPolyPhenPred(String polyPhenPred) {
		this.polyPhenPred = polyPhenPred;
	}
	public String getFathmmPred() {
		return fathmmPred;
	}
	public void setFathmmPred(String fathmmPred) {
		this.fathmmPred = fathmmPred;
	}
	public Double getPercentDamagingPredictions() {
		return percentDamagingPredictions;
	}
	public void setPercentDamagingPredictions(Double percentDamagingPredictions) {
		this.percentDamagingPredictions = percentDamagingPredictions;
	}
	public Integer getTotalVariantPredictions() {
		return totalVariantPredictions;
	}
	public void setTotalVariantPredictions(Integer totalVariantPredictions) {
		this.totalVariantPredictions = totalVariantPredictions;
	}
	public Integer getDamagingVariantsPredictions() {
		return damagingVariantsPredictions;
	}
	public void setDamagingVariantsPredictions(Integer damagingVariantsPredictions) {
		this.damagingVariantsPredictions = damagingVariantsPredictions;
	}
	public Integer getAllSSPredictions() {
		return allSSPredictions;
	}
	public void setAllSSPredictions(Integer allSSPredictions) {
		this.allSSPredictions = allSSPredictions;
	}
	public Integer getSsPred15() {
		return ssPred15;
	}
	public void setSsPred15(Integer ssPred15) {
		this.ssPred15 = ssPred15;
	}
	public Integer getSsPred45() {
		return ssPred45;
	}
	public void setSsPred45(Integer ssPred45) {
		this.ssPred45 = ssPred45;
	}

	
	
	
	
	
	public Double getMetaLrScore() {
		return metaLrScore;
	}
	public void setMetaLrScore(Double metaLrScore) {
		this.metaLrScore = metaLrScore;
	}
	public String getMetaLrPred() {
		return metaLrPred;
	}
	public void setMetaLrPred(String metaLrPred) {
		this.metaLrPred = metaLrPred;
	}
	public String getMetaSvmPred() {
		return metaSvmPred;
	}
	public void setMetaSvmPred(String metaSvmPred) {
		this.metaSvmPred = metaSvmPred;
	}
	public String getRevelPred() {
		return revelPred;
	}
	public void setRevelPred(String revelPred) {
		this.revelPred = revelPred;
	}
	public String getCaddPred() {
		return caddPred;
	}
	public void setCaddPred(String caddPred) {
		this.caddPred = caddPred;
	}
	public String getRefSeqId() {
		return refSeqId;
	}
	public void setRefSeqId(String refSeqId) {
		this.refSeqId = refSeqId;
	}
	public List<Variants> getVariants() {
		return variants;
	}
	public void setVariants(List<Variants> variants) {
		this.variants = variants;
	}
	public String getRmsk() {
		return rmsk;
	}
	public void setRmsk(String rmsk) {
		this.rmsk = rmsk;
	}
	public String getGeneName() {
		return geneName;
	}
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	public String getAcmg() {
		return acmg;
	}
	public void setAcmg(String acmg) {
		this.acmg = acmg;
	}
	public String getAcmgEvidence() {
		return acmgEvidence;
	}
	public void setAcmgEvidence(String acmgEvidence) {
		this.acmgEvidence = acmgEvidence;
	}
	public String getgNomen() {
		return gNomen;
	}
	public void setgNomen(String gNomen) {
		this.gNomen = gNomen;
	}
	public String getcNomen() {
		return cNomen;
	}
	public void setcNomen(String cNomen) {
		this.cNomen = cNomen;
	}
	public String getpNomen() {
		return pNomen;
	}
	public void setpNomen(String pNomen) {
		this.pNomen = pNomen;
	}
	public String getRsId() {
		return rsId;
	}
	public void setRsId(String rsId) {
		this.rsId = rsId;
	}
	public String getClinVarSIgnificance() {
		return clinVarSIgnificance;
	}
	public void setClinVarSIgnificance(String clinVarSIgnificance) {
		this.clinVarSIgnificance = clinVarSIgnificance;
	}
	public String getClinVarPhenotypes() {
		return clinVarPhenotypes;
	}
	public void setClinVarPhenotypes(String clinVarPhenotypes) {
		this.clinVarPhenotypes = clinVarPhenotypes;
	}
	public String getImpactSeverity() {
		return impactSeverity;
	}
	public void setImpactSeverity(String impactSeverity) {
		this.impactSeverity = impactSeverity;
	}
	public String getImpact() {
		return impact;
	}
	public void setImpact(String impact) {
		this.impact = impact;
	}
	public String getVarType() {
		return varType;
	}
	public void setVarType(String varType) {
		this.varType = varType;
	}
	public String getCodingEffect() {
		return codingEffect;
	}
	public void setCodingEffect(String codingEffect) {
		this.codingEffect = codingEffect;
	}
	public String getExon() {
		return exon;
	}
	public void setExon(String exon) {
		this.exon = exon;
	}
	public String getIntron() {
		return intron;
	}
	public void setIntron(String intron) {
		this.intron = intron;
	}
	public String getTranscriptLength() {
		return transcriptLength;
	}
	public void setTranscriptLength(String transcriptLength) {
		this.transcriptLength = transcriptLength;
	}
	public String getLocalSpliceEffect() {
		return localSpliceEffect;
	}
	public void setLocalSpliceEffect(String localSpliceEffect) {
		this.localSpliceEffect = localSpliceEffect;
	}
	public String getIsConserved() {
		return isConserved;
	}
	public void setIsConserved(String isConserved) {
		this.isConserved = isConserved;
	}
	public String getPubmedId() {
		return pubmedId;
	}
	public void setPubmedId(String pubmedId) {
		this.pubmedId = pubmedId;
	}
	public Double getSiftScore() {
		return siftScore;
	}
	public void setSiftScore(Double siftScore) {
		this.siftScore = siftScore;
	}
	public Double getPolyPhenScore() {
		return polyPhenScore;
	}
	public void setPolyPhenScore(Double polyPhenScore) {
		this.polyPhenScore = polyPhenScore;
	}
	public Double getFathmmScore() {
		return fathmmScore;
	}
	public void setFathmmScore(Double fathmmScore) {
		this.fathmmScore = fathmmScore;
	}
	public Double getMetaSvmScore() {
		return metaSvmScore;
	}
	public void setMetaSvmScore(Double metaSvmScore) {
		this.metaSvmScore = metaSvmScore;
	}
	public Double getRevelScore() {
		return revelScore;
	}
	public void setRevelScore(Double revelScore) {
		this.revelScore = revelScore;
	}
	public Double getCaddScaledScore() {
		return caddScaledScore;
	}
	public void setCaddScaledScore(Double caddScaledScore) {
		this.caddScaledScore = caddScaledScore;
	}
	public Double getWtMaxEntScore() {
		return wtMaxEntScore;
	}
	public void setWtMaxEntScore(Double wtMaxEntScore) {
		this.wtMaxEntScore = wtMaxEntScore;
	}
	public Double getVarMaxEntScore() {
		return varMaxEntScore;
	}
	public void setVarMaxEntScore(Double varMaxEntScore) {
		this.varMaxEntScore = varMaxEntScore;
	}
	public Double getWtNnsScore() {
		return wtNnsScore;
	}
	public void setWtNnsScore(Double wtNnsScore) {
		this.wtNnsScore = wtNnsScore;
	}
	public Double getVarNnsScore() {
		return varNnsScore;
	}
	public void setVarNnsScore(Double varNnsScore) {
		this.varNnsScore = varNnsScore;
	}
	public Double getWtGsScore() {
		return wtGsScore;
	}
	public void setWtGsScore(Double wtGsScore) {
		this.wtGsScore = wtGsScore;
	}
	public Double getVarGsScore() {
		return varGsScore;
	}
	public void setVarGsScore(Double varGsScore) {
		this.varGsScore = varGsScore;
	}
	public Double getWtSsfScore() {
		return wtSsfScore;
	}
	public void setWtSsfScore(Double wtSsfScore) {
		this.wtSsfScore = wtSsfScore;
	}
	public Double getVarSsfScore() {
		return varSsfScore;
	}
	public void setVarSsfScore(Double varSsfScore) {
		this.varSsfScore = varSsfScore;
	}
	public Double getGnomadAltFreqAll() {
		return gnomadAltFreqAll;
	}
	public void setGnomadAltFreqAll(Double gnomadAltFreqAll) {
		this.gnomadAltFreqAll = gnomadAltFreqAll;
	}
	public Double getGnomadAltFreqNfe() {
		return gnomadAltFreqNfe;
	}
	public void setGnomadAltFreqNfe(Double gnomadAltFreqNfe) {
		this.gnomadAltFreqNfe = gnomadAltFreqNfe;
	}
	public Double getGnomadAltFreqAfr() {
		return gnomadAltFreqAfr;
	}
	public void setGnomadAltFreqAfr(Double gnomadAltFreqAfr) {
		this.gnomadAltFreqAfr = gnomadAltFreqAfr;
	}
	public Double getGnomadAltFreqEas() {
		return gnomadAltFreqEas;
	}
	public void setGnomadAltFreqEas(Double gnomadAltFreqEas) {
		this.gnomadAltFreqEas = gnomadAltFreqEas;
	}
	public Double getGnomadAltFreqSas() {
		return gnomadAltFreqSas;
	}
	public void setGnomadAltFreqSas(Double gnomadAltFreqSas) {
		this.gnomadAltFreqSas = gnomadAltFreqSas;
	}
	public Double getExacAll() {
		return exacAll;
	}
	public void setExacAll(Double exacAll) {
		this.exacAll = exacAll;
	}
	public Double getExacAfr() {
		return exacAfr;
	}
	public void setExacAfr(Double exacAfr) {
		this.exacAfr = exacAfr;
	}
	public Double getExacEas() {
		return exacEas;
	}
	public void setExacEas(Double exacEas) {
		this.exacEas = exacEas;
	}
	public Double getExacNfe() {
		return exacNfe;
	}
	public void setExacNfe(Double exacNfe) {
		this.exacNfe = exacNfe;
	}
	public Double getExacSas() {
		return exacSas;
	}
	public void setExacSas(Double exacSas) {
		this.exacSas = exacSas;
	}
	
	
	
	
	@Embeddable
	public static class AnnotationId implements Serializable{

		
		
		/**
		 * 
		 */
		private static final long serialVersionUID = -3734928631771824706L;
		private String chr;
		private Integer start;
		private Integer end;
		private String ref;
		private String alt;
		
		public AnnotationId() {}
		
		public AnnotationId(String chr, Integer start, Integer end, String ref, String alt) {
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
