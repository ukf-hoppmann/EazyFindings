package de.hoppmann.databases.dataDB.variants;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Index;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import de.hoppmann.dataReadIn.CalculateOwnMafs;

// import de.hoppmann.dataReadIn.CalculateOwnMaf;

@Entity
@Table(name = "annotation", indexes = {
		@Index(name = "impact_idx", columnList = "impactSeverity")
})
public class Annotation {



	@EmbeddedId
	private AnnotationId annotationId;

	/*
	 * associate with variants table
	 * 	one variant one annotation
	 */


	@OneToMany (mappedBy = "variantId.annotation", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
	private List<Variant> variant;

	@OneToOne (mappedBy = "annotation", fetch = FetchType.LAZY)
	private AnnotationNotes annotationNotes;

	@Lob
	private String geneName = "";
	@Lob
	private String acmg = "";
	@Lob
	private String acmgEvidence = "";
	@Lob
	private String gNomen = "";
	@Lob
	private String cNomen = "";
	@Lob
	private String pNomen = "";
	@Lob
	private String rsId = "";
	@Lob
	private String clinVarSignificance = "";
	@Lob
	private String clinVarPhenotypes = "";
	private String impactSeverity = "";
	@Lob
	private String impact = "";
	@Lob
	private String varType = "";
	@Lob
	private String codingEffect = "";
	@Lob
	private String exon = "";
	@Lob
	private String intron = "";
	@Lob
	private String localSpliceEffect = "";
	@Lob
	private String isConserved = "";
	@Lob
	private String pubmedId = "";
	@Lob
	private String rmsk = "";
	@Lob
	private String refSeqId = "";


	//// variant impact prediction scores
	private Double percentDamagingPredictions = null;
	private Integer totalVariantPredictions = null;
	private Integer damagingVariantsPredictions = null;

	private Double siftScore = null;
	@Lob
	private String siftPred = "";
	private Double polyPhenScore = null;
	@Lob
	private String polyPhenPred = "";
	private Double fathmmScore = null;
	@Lob
	private String fathmmPred = "";
	private Double metaLrScore = null;
	@Lob
	private String metaLrPred = "";
	private Double metaSvmScore = null;
	@Lob
	private String metaSvmPred = "";
	private Double revelScore = null;
	@Lob
	private String revelPred = "";
	private Double caddScaledScore = null;
	@Lob
	private String caddPred = "";

	//// Splice side prediction scores
	@Lob
	private String wtMaxEntScore = null;
	@Lob
	private String varMaxEntScore = null;
	@Lob
	private String wtNnsScore = null;
	@Lob
	private String varNnsScore = null;
	@Lob
	private String wtGsScore = null;
	@Lob
	private String varGsScore = null;
	@Lob
	private String wtSsfScore = null;
	@Lob
	private String varSsfScore = null;

	protected Integer ssPred15 = 0;
	protected Integer ssPred45 = 0;
	protected Integer allSSPredictions = 0;
	protected Double ssPred15Dec = 0.0;
	protected Double ssPred45Dec = 0.0;

	//// alleleFrequencies
	private Double gnomadAltFreqAll = null;
	private Double gnomadAltFreqNfe = null;
	private Double gnomadAltFreqAfr = null;
	private Double gnomadAltFreqEas = null;
	private Double gnomadAltFreqSas = null;
	private Integer gnomadHetCount = null;
	private Integer gnomadHomCount = null;
	

	private Double exacAll = null;
	private Double exacAfr = null;
	private Double exacEas = null;
	private Double exacNfe = null;
	private Double exacSas = null;

	@Transient
	private Double ownMaf = null;
	
	

	public Annotation() {}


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

	public List<Variant> getVariant() {
		return variant;
	}
	public void setVariant(List<Variant> variant) {
		this.variant = variant;
	}
	public AnnotationNotes getAnnotationNotes() {
		if (annotationNotes == null) {
			annotationNotes = new AnnotationNotes(this);

		}
		return annotationNotes;
	}
	public void setAnnotationNotes(AnnotationNotes annotationNotes) {
		this.annotationNotes = annotationNotes;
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




	public String getSiftPred() {
		return siftPred;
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
	public List<Variant> getVariants() {
		return variant;
	}
	public void setVariants(List<Variant> variants) {
		this.variant = variants;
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
	public String getClinVarSignificance() {
		return clinVarSignificance;
	}
	public void setClinVarSignificance(String clinVarSIgnificance) {
		this.clinVarSignificance = clinVarSIgnificance;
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
	public Integer getGnomadHetCount() {
		return gnomadHetCount;
	}
	public void setGnomadHetCount(Integer gnomadHetCount) {
		this.gnomadHetCount = gnomadHetCount;
	}
	public Integer getGnomadHomCount() {
		return gnomadHomCount;
	}
	public void setGnomadHomCount(Integer gnomadHomCount) {
		this.gnomadHomCount = gnomadHomCount;
	}
	public String getWtMaxEntScore() {
		return wtMaxEntScore;
	}
	public void setWtMaxEntScore(String wtMaxEntScore) {
		this.wtMaxEntScore = wtMaxEntScore;
	}
	public String getVarMaxEntScore() {
		return varMaxEntScore;
	}

	public void setVarMaxEntScore(String varMaxEntScore) {
		this.varMaxEntScore = varMaxEntScore;
	}

	public String getWtNnsScore() {
		return wtNnsScore;
	}

	public void setWtNnsScore(String wtNnsScore) {
		this.wtNnsScore = wtNnsScore;
	}
	public String getVarNnsScore() {
		return varNnsScore;
	}
	public void setVarNnsScore(String varNnsScore) {
		this.varNnsScore = varNnsScore;
	}
	public String getWtGsScore() {
		return wtGsScore;
	}
	public void setWtGsScore(String wtGsScore) {
		this.wtGsScore = wtGsScore;
	}
	public String getVarGsScore() {
		return varGsScore;
	}
	public void setVarGsScore(String varGsScore) {
		this.varGsScore = varGsScore;
	}
	public String getWtSsfScore() {
		return wtSsfScore;
	}
	public void setWtSsfScore(String wtSsfScore) {
		this.wtSsfScore = wtSsfScore;
	}
	public String getVarSsfScore() {
		return varSsfScore;
	}
	public void setVarSsfScore(String varSsfScore) {
		this.varSsfScore = varSsfScore;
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
	public Double getOwnMaf() {
		if (ownMaf == null) {
			this.ownMaf = CalculateOwnMafs.run(this); 
			return ownMaf;
		} else { 
			return ownMaf;
		}
	}
}
