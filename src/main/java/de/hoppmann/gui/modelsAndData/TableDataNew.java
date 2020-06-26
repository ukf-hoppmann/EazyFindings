package de.hoppmann.gui.modelsAndData;

public class TableDataNew {



	private String evidences;
	private String numberOfEvidences;
	private Boolean keep = true;
	private Boolean isSelected = false;
	private String notes = "";
	
	
	private String gene;
	private String OMIM;
	private String ACMG;
	private String gNomen;
	private String cNomen;
	private String pNomen;
	private String rsId;
	private String clinVarClinSignifs;
	private String clinVarPhenotypes;
	private String percentDamagingPredictions;
	private String totalPredictions;
	private String damagingPredictions;
	private String siftScore;
	private String siftPred;
	private String polyPhenScore;
	private String polyphenPred;
	private String fathmmScore;
	private String fathmmPred;
	private String metalrScore;
	private String metalrPred;
	private String metasvmScore;
	private String metasvmPred;
	private String revelScore;
	private String revelPred;
	private String caddScore;
	private String caddPred;
	private String SSPred15;
	private String SSPred45;
	private String allSSPred;
	private String SSPred15Dec;
	private String SSPred45Dec;
	private String gnomadAll;
	private String gnomadNfe;
	private String gnomadAfr;
	private String gnomadEas;
	private String gnomadSas;
	private String start;
	private String end;
	private String chr;
	private String impactSeverity;
	private String impact;
	private String varType;
	private String codingEffect;
	private String exon;
	private String intron;
	private String transLen;
	private String localSpliceEffect;
	private String rmsk;
	private String isConserved;
	private String pubmed;
	
	
	
	
	
	
	private void getMapOfAttributes () {
		
		
		
		
	}
	
	
	
	
	
	
	
    private boolean checkForNotes() {
    	if (notes.isEmpty() || notes.equals("")) {
    		return false;
    	} else {
    		return true;
    	}
    	
    }

    
    public boolean hasNotes () {
    	return checkForNotes();
    }


	public String getEvidences() {
		return evidences;
	}


	public void setEvidences(String evidences) {
		this.evidences = evidences;
	}


	public String getNumberOfEvidences() {
		return numberOfEvidences;
	}


	public void setNumberOfEvidences(String numberOfEvidences) {
		this.numberOfEvidences = numberOfEvidences;
	}


	public Boolean getKeep() {
		return keep;
	}


	public void setKeep(Boolean keep) {
		this.keep = keep;
	}


	public Boolean getIsSelected() {
		return isSelected;
	}


	public void setIsSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}


	public String getNotes() {
		return notes;
	}


	public void setNotes(String notes) {
		this.notes = notes;
	}


	public String getGene() {
		return gene;
	}


	public void setGene(String gene) {
		this.gene = gene;
	}


	public String getOMIM() {
		return OMIM;
	}


	public void setOMIM(String oMIM) {
		OMIM = oMIM;
	}


	public String getACMG() {
		return ACMG;
	}


	public void setACMG(String aCMG) {
		ACMG = aCMG;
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


	public String getClinVarClinSignifs() {
		return clinVarClinSignifs;
	}


	public void setClinVarClinSignifs(String clinVarClinSignifs) {
		this.clinVarClinSignifs = clinVarClinSignifs;
	}


	public String getClinVarPhenotypes() {
		return clinVarPhenotypes;
	}


	public void setClinVarPhenotypes(String clinVarPhenotypes) {
		this.clinVarPhenotypes = clinVarPhenotypes;
	}


	public String getPercentDamagingPredictions() {
		return percentDamagingPredictions;
	}


	public void setPercentDamagingPredictions(String percentDamagingPredictions) {
		this.percentDamagingPredictions = percentDamagingPredictions;
	}


	public String getTotalPredictions() {
		return totalPredictions;
	}


	public void setTotalPredictions(String totalPredictions) {
		this.totalPredictions = totalPredictions;
	}


	public String getDamagingPredictions() {
		return damagingPredictions;
	}


	public void setDamagingPredictions(String damagingPredictions) {
		this.damagingPredictions = damagingPredictions;
	}


	public String getSiftScore() {
		return siftScore;
	}


	public void setSiftScore(String siftScore) {
		this.siftScore = siftScore;
	}


	public String getSiftPred() {
		return siftPred;
	}


	public void setSiftPred(String siftPred) {
		this.siftPred = siftPred;
	}


	public String getPolyPhenScore() {
		return polyPhenScore;
	}


	public void setPolyPhenScore(String polyPhenScore) {
		this.polyPhenScore = polyPhenScore;
	}


	public String getPolyphenPred() {
		return polyphenPred;
	}


	public void setPolyphenPred(String polyphenPred) {
		this.polyphenPred = polyphenPred;
	}


	public String getFathmmScore() {
		return fathmmScore;
	}


	public void setFathmmScore(String fathmmScore) {
		this.fathmmScore = fathmmScore;
	}


	public String getFathmmPred() {
		return fathmmPred;
	}


	public void setFathmmPred(String fathmmPred) {
		this.fathmmPred = fathmmPred;
	}


	public String getMetalrScore() {
		return metalrScore;
	}


	public void setMetalrScore(String metalrScore) {
		this.metalrScore = metalrScore;
	}


	public String getMetalrPred() {
		return metalrPred;
	}


	public void setMetalrPred(String metalrPred) {
		this.metalrPred = metalrPred;
	}


	public String getMetasvmScore() {
		return metasvmScore;
	}


	public void setMetasvmScore(String metasvmScore) {
		this.metasvmScore = metasvmScore;
	}


	public String getMetasvmPred() {
		return metasvmPred;
	}


	public void setMetasvmPred(String metasvmPred) {
		this.metasvmPred = metasvmPred;
	}


	public String getRevelScore() {
		return revelScore;
	}


	public void setRevelScore(String revelScore) {
		this.revelScore = revelScore;
	}


	public String getRevelPred() {
		return revelPred;
	}


	public void setRevelPred(String revelPred) {
		this.revelPred = revelPred;
	}


	public String getCaddScore() {
		return caddScore;
	}


	public void setCaddScore(String caddScore) {
		this.caddScore = caddScore;
	}


	public String getCaddPred() {
		return caddPred;
	}


	public void setCaddPred(String caddPred) {
		this.caddPred = caddPred;
	}


	public String getSSPred15() {
		return SSPred15;
	}


	public void setSSPred15(String sSPred15) {
		SSPred15 = sSPred15;
	}


	public String getSSPred45() {
		return SSPred45;
	}


	public void setSSPred45(String sSPred45) {
		SSPred45 = sSPred45;
	}


	public String getAllSSPred() {
		return allSSPred;
	}


	public void setAllSSPred(String allSSPred) {
		this.allSSPred = allSSPred;
	}


	public String getSSPred15Dec() {
		return SSPred15Dec;
	}


	public void setSSPred15Dec(String sSPred15Dec) {
		SSPred15Dec = sSPred15Dec;
	}


	public String getSSPred45Dec() {
		return SSPred45Dec;
	}


	public void setSSPred45Dec(String sSPred45Dec) {
		SSPred45Dec = sSPred45Dec;
	}


	public String getGnomadAll() {
		return gnomadAll;
	}


	public void setGnomadAll(String gnomadAll) {
		this.gnomadAll = gnomadAll;
	}


	public String getGnomadNfe() {
		return gnomadNfe;
	}


	public void setGnomadNfe(String gnomadNfe) {
		this.gnomadNfe = gnomadNfe;
	}


	public String getGnomadAfr() {
		return gnomadAfr;
	}


	public void setGnomadAfr(String gnomadAfr) {
		this.gnomadAfr = gnomadAfr;
	}


	public String getGnomadEas() {
		return gnomadEas;
	}


	public void setGnomadEas(String gnomadEas) {
		this.gnomadEas = gnomadEas;
	}


	public String getGnomadSas() {
		return gnomadSas;
	}


	public void setGnomadSas(String gnomadSas) {
		this.gnomadSas = gnomadSas;
	}


	public String getStart() {
		return start;
	}


	public void setStart(String start) {
		this.start = start;
	}


	public String getEnd() {
		return end;
	}


	public void setEnd(String end) {
		this.end = end;
	}


	public String getChr() {
		return chr;
	}


	public void setChr(String chr) {
		this.chr = chr;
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


	public String getTransLen() {
		return transLen;
	}


	public void setTransLen(String transLen) {
		this.transLen = transLen;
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


	public String getPubmed() {
		return pubmed;
	}


	public void setPubmed(String pubmed) {
		this.pubmed = pubmed;
	}


	public String getRmsk() {
		return rmsk;
	}


	public void setRmsk(String rmsk) {
		this.rmsk = rmsk;
	}
	
	

    
	

	
	
	
}
