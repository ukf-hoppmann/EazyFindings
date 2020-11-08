package de.hoppmann.gui.modelsAndData;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.geneInfoDB.CCDS;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;

public class TableDatas {



	private String evidences;
	private String numberOfEvidences;
	private Boolean keep = true;
	private Boolean isSelected = false;
	private Boolean isCausal = false;
	private Boolean isArtifact = false;
	private String notes = "";
	
	
	// Variants DB
	private Map<String, GtData> gtInfo = new HashMap<String, TableData.GtData>();
	private String start= "";
	private String end= "";
	private String chr= "";
	private String ref= "";
	private String alt= "";
	
	
	// Annotations
	private String gene= "";
	private String acmg= "";
	private String gNomen= "";
	private String cNomen= "";
	private String pNomen= "";
	private String rsId= "";
	private String clinVarClinSignifs= "";
	private String clinVarPhenotypes= "";
	private String percentDamagingPredictions= "";
	private String totalPredictions= "";
	private String damagingPredictions= "";
	private String siftScore= "";
	private String siftPred= "";
	private String polyPhenScore= "";
	private String polyphenPred= "";
	private String fathmmScore= "";
	private String fathmmPred= "";	
	private String metalrScore= "";
	private String metalrPred= "";
	private String metasvmScore= "";
	private String metasvmPred= "";
	private String revelScore= "";
	private String revelPred= "";
	private String caddScore= "";
	private String caddPred= "";
	private String ssPred15= "";
	private String ssPred45= "";
	private String allSSPred= "";
	private String ssPred15Dec= "";
	private String ssPred45Dec= "";
	private String gnomadAll= "";
	private String gnomadNfe= "";
	private String gnomadAfr= "";
	private String gnomadEas= "";
	private String gnomadSas= "";
	private String impactSeverity= "";
	private String impact= "";
	private String varType= "";
	private String codingEffect= "";
	private String exon= "";
	private String intron= "";
	private String localSpliceEffect= "";
	private String rmsk= "";
	private String isConserved= "";
	private String pubmed= "";
	
	
	/*
	 * Data extracted from OMIM DB
	 */
	private int ar = 0;
	private int ad = 0;
	private int xlr = 0;
	private int xld = 0;
	private String omimGeneId = "";
	private String omimPhenotypes = "";
	private String omimPhenoId = "";
	
	
	/*
	 * Data extracted from CCDS DB
	 */
	private Integer transLen;

	
	
	
	/*
	 * Data extrated from dbNsfp
	 */
	private String refSeqId = "";

	
	
	public TableData() {}
	
	public TableData(String geneName) {
		setGene(geneName);
	}
	
	
	
	
	
	private String checkNull(String inputString) {
		
		if (inputString == null || inputString.matches("null"))
			return "";
		else
			return inputString;
	}
	
	
    private boolean checkForNotes() {
    	if (notes.isEmpty() || notes.equals("")) {
    		return false;
    	} else {
    		return true;
    	}
    	
    }

    
    
    private void retrieveOmimData () {
    	
    	GeneInfoDB geneInfoDb = DbConnectionHolder.getInstance().getGeneInfoDB();
    	Set<String> geneSet = new HashSet<String>(Arrays.asList(gene.split(",")));
    	List<String> omimPhenoList = new LinkedList<String>();
    	List<String> omimPhenoIdList = new LinkedList<String>();
    	List<String> omimGeneIdList = new LinkedList<String>();
    	for (String curGene : geneSet) {
    		List<OMIM> omimList = geneInfoDb.getOmimInfoByGene(curGene);
    		for (OMIM curOmim : omimList) {
    			if (curOmim.getAD() == 1)
    				ad = 1;
    			if (curOmim.getAR() == 1)
    				ar = 1;
    			if (curOmim.getXLD() == 1)
    				xld = 1;
    			if (curOmim.getXLR() == 1)
    				xlr = 1;
    			
    			if (curOmim.getPhenotypes() != null && !curOmim.getPhenotypes().equals(""))
    				omimPhenoList.add(curOmim.getPhenotypes());
    			
    			if (curOmim.getPhenoMimId() != null && !curOmim.getPhenoMimId().equals(""))
    				omimPhenoIdList.add(curOmim.getPhenoMimId());
    			
    			if (curOmim.getOmimGeneId() != null)
    				omimGeneIdList.add(curOmim.getOmimGeneId().toString());
    		}
    	}

    	omimPhenotypes = String.join(";", omimPhenoList);
    	omimPhenoId = String.join(", ", omimPhenoIdList);
    	omimGeneId = String.join(", ", omimGeneIdList);
    	
    }
    
    
    
    
    
    private void retrieveCcdsData () {
    	GeneInfoDB geneInfoDB = DbConnectionHolder.getInstance().getGeneInfoDB();
    	Set<String> geneSet = new HashSet<String>(Arrays.asList(gene.split(",")));
    	Set<Integer> geneLengthSet = new HashSet<Integer>();
    	
    	
    	for (String curGene : geneSet) {
    		List<CCDS> ccdsList = geneInfoDB.getCCDSinfoByGene(curGene);
    		for (CCDS curCcds : ccdsList) {
    			
    			if (curCcds.getCds_length() != null)
    				geneLengthSet.add(curCcds.getCds_length());
    			
    			
    		}
    	}
    	
    	if (geneLengthSet.size() > 0)
    		transLen = Collections.max(geneLengthSet);
    	
    }
    
    
    
    
    
    

	public String get(String varName) {
		
		
	if (varName.matches(HeaderNaming.GENE))
		return gene;
	else if (varName.matches(HeaderNaming.ACMG))		
		return acmg;
	else if (varName.matches(HeaderNaming.GNOMEN))		
		return gNomen;
	else if (varName.matches(HeaderNaming.CNOMEN))		
		return cNomen;
	else if (varName.matches(HeaderNaming.PNOMEN))		
		return pNomen;
	else if (varName.matches(HeaderNaming.RSID))		
		return rsId;
	else if (varName.matches(HeaderNaming.CLINVAR_CLINSIGNIFS))		
		return clinVarClinSignifs;
	else if (varName.matches(HeaderNaming.CLINVAR_PHENOTYPES))		
		return clinVarPhenotypes;
	else if (varName.matches(HeaderNaming.PERCENT_DAMAGING_PREDICTIONS))		
		return percentDamagingPredictions;
	else if (varName.matches(HeaderNaming.TOTAL_PREDICTIONS))		
		return totalPredictions;
	else if (varName.matches(HeaderNaming.DAMAGING_PREDICTIONS))		
		return damagingPredictions;
	else if (varName.matches(HeaderNaming.SIFT_SCORE))		
		return siftScore;
	else if (varName.matches(HeaderNaming.SIFT_PRED))		
		return siftPred;
	else if (varName.matches(HeaderNaming.POLYPHEN_SCORE))		
		return polyPhenScore;
	else if (varName.matches(HeaderNaming.POLYPHEN_PRED))		
		return polyphenPred;
	else if (varName.matches(HeaderNaming.FATHMM_SCORE))		
		return fathmmScore;
	else if (varName.matches(HeaderNaming.FATHMM_PRED))		
		return fathmmPred;
	else if (varName.matches(HeaderNaming.METALR_SCORE))		
		return metalrScore;
	else if (varName.matches(HeaderNaming.METALR_PRED))		
		return metalrPred;
	else if (varName.matches(HeaderNaming.METASVM_SCORE))		
		return metasvmScore;
	else if (varName.matches(HeaderNaming.METASVM_PRED))		
		return metasvmPred;
	else if (varName.matches(HeaderNaming.REVEL_SCORE))		
		return revelScore;
	else if (varName.matches(HeaderNaming.REVEL_PRED))		
		return revelPred;
	else if (varName.matches(HeaderNaming.CADD_SCORE))		
		return caddScore;
	else if (varName.matches(HeaderNaming.CADD_PRED))		
		return caddPred;
	else if (varName.matches(HeaderNaming.SS_PRED_15))		
		return ssPred15;
	else if (varName.matches(HeaderNaming.SS_PRED_45))		
		return ssPred45;
	else if (varName.matches(HeaderNaming.ALL_SS_PRED))		
		return allSSPred;
	else if (varName.matches(HeaderNaming.SS_PRED_15_DEC))		
		return ssPred15Dec;
	else if (varName.matches(HeaderNaming.INPUT_SSPRED45DEC))		
		return ssPred45Dec;
	else if (varName.matches(HeaderNaming.GNOMAD_ALL))
		return gnomadAll;
	else if (varName.matches(HeaderNaming.GNOMAD_NFE))	
		return gnomadNfe;
	else if (varName.matches(HeaderNaming.GNOMAD_AFR))
		return gnomadAfr;
	else if (varName.matches(HeaderNaming.GNOMAD_EAS))	
		return gnomadEas;
	else if (varName.matches(HeaderNaming.GNOMAD_SAS))
		return gnomadSas;
	else if (varName.matches(HeaderNaming.START))	
		return start;
	else if (varName.matches(HeaderNaming.END))
		return end;
	else if (varName.matches(HeaderNaming.CHR))	
		return chr;
	else if (varName.matches(HeaderNaming.REF))
		return ref;
	else if (varName.matches(HeaderNaming.ALT))
		return alt;
	else if (varName.matches(HeaderNaming.IMPACT_SEVERITY))
		return impactSeverity;
	else if (varName.matches(HeaderNaming.IMPACT))	
		return impact;
	else if (varName.matches(HeaderNaming.VARTYPE))
		return varType;
	else if (varName.matches(HeaderNaming.CODING_EFFECT))		
		return codingEffect;
	else if (varName.matches(HeaderNaming.EXON))
		return exon;
	else if (varName.matches(HeaderNaming.INTRON))	
		return intron;
	else if (varName.matches(HeaderNaming.TRANSCRIPT_LENGTH))
		return String.valueOf(transLen);
	else if (varName.matches(HeaderNaming.LOCAL_SPLICE_EFFECT))	
		return localSpliceEffect;
	else if (varName.matches(HeaderNaming.RMSK))
		return rmsk;
	else if (varName.matches(HeaderNaming.IS_CONSERVED))	
		return isConserved;
	else if (varName.matches(HeaderNaming.PUBMED))
		return pubmed;
	else if (varName.matches(HeaderNaming.AR))	
		return String.valueOf(ar);
	else if (varName.matches(HeaderNaming.AD))
		return String.valueOf(ad);
	else if (varName.matches(HeaderNaming.XLR))
		return String.valueOf(xlr);
	else if (varName.matches(HeaderNaming.XLD))
		return String.valueOf(xld);
	else if (varName.matches(HeaderNaming.OMIM_GENE_ID))
		return omimGeneId;
	else if (varName.matches(HeaderNaming.OMIM_PHENOTYPES))
		return omimPhenotypes;
	else if (varName.matches(HeaderNaming.OMIM_PHENO_ID))
		return omimPhenoId;
	else if (varName.matches(HeaderNaming.REFSEQ_ID))
		return refSeqId;
	else return "";
		
		
	}
	
	
    
    
    
    
    
    
    
    
    public void addGtDepth (String patId, String gtDepth) {
    	
    	if (!gtInfo.containsKey(patId)) {
    		GtData gtData = new GtData();
    		gtData.setGtDepth(gtDepth);
    		gtInfo.put(patId, gtData);
    	} else {
    		gtInfo.get(patId).setGtDepth(gtDepth);;
    	}
    }
    
    
    public String getGtDepth (String patId) {
    	return gtInfo.get(patId).getGtDepth();
    }
    
    
    
    public void addGtType (String patId, String gtType) {
    	if (!gtInfo.containsKey(patId)) {
    		GtData gtData = new GtData();
    		gtData.setGtType(gtType);
    		gtInfo.put(patId, gtData);
    		gtInfo.put(patId, gtData);
    	} else {
    		gtInfo.get(patId).setGtType(gtType);
    	}
    }
    
    
    public String getGtType (String patId) {
    	return gtInfo.get(patId).getGtType();
    }
    
    
    public boolean hasNotes () {
    	return checkForNotes();
    }


	public String getEvidences() {
		return evidences;
	}


	public void setEvidences(String evidences) {
		this.evidences = checkNull(evidences);
	}


	public String getNumberOfEvidences() {
		return numberOfEvidences;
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
		this.notes = checkNull(notes);
	}


	
	public Boolean getIsCausal() {
		return isCausal;
	}

	public void setIsCausal(Boolean isCausal) {
		this.isCausal = isCausal;
	}

	public Boolean getIsArtifact() {
		return isArtifact;
	}

	public void setIsArtifact(Boolean isArtifact) {
		this.isArtifact = isArtifact;
	}


	public void setGene(String gene) {
		this.gene = checkNull(gene);
		retrieveOmimData();
		retrieveCcdsData();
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
	
	public String getGene() {
		return gene;
	}
	
	public void setOMIM(String omim) {
		omim = checkNull(omim);
	}


	public String getACMG() {
		return acmg;
	}


	public void setACMG(String acmg) {
		this.acmg = checkNull(acmg);
	}


	public String getgNomen() {
		return gNomen;
	}


	public void setgNomen(String gNomen) {
		this.gNomen = checkNull(gNomen);
	}


	public String getcNomen() {
		return cNomen;
	}


	public void setcNomen(String cNomen) {
		this.cNomen = checkNull(cNomen);
	}


	public String getpNomen() {
		return pNomen;
	}


	public void setpNomen(String pNomen) {
		this.pNomen = checkNull(pNomen);
	}


	public String getRsId() {
		return rsId;
	}


	public void setRsId(String rsId) {
		this.rsId = checkNull(rsId);
	}


	public String getClinVarClinSignifs() {
		return clinVarClinSignifs;
	}


	public void setClinVarClinSignifs(String clinVarClinSignifs) {
		this.clinVarClinSignifs = checkNull(clinVarClinSignifs);
	}


	public String getClinVarPhenotypes() {
		return clinVarPhenotypes;
	}


	public void setClinVarPhenotypes(String clinVarPhenotypes) {
		this.clinVarPhenotypes = checkNull(clinVarPhenotypes);
	}


	public String getPercentDamagingPredictions() {
		return percentDamagingPredictions;
	}


	public void setPercentDamagingPredictions(String percentDamagingPredictions) {
		this.percentDamagingPredictions = checkNull(percentDamagingPredictions);
	}


	public String getTotalPredictions() {
		return totalPredictions;
	}


	public void setTotalPredictions(String totalPredictions) {
		this.totalPredictions = checkNull(totalPredictions);
	}


	public String getDamagingPredictions() {
		return damagingPredictions;
	}


	public void setDamagingPredictions(String damagingPredictions) {
		this.damagingPredictions = checkNull(damagingPredictions);
	}


	public String getSiftScore() {
		return siftScore;
	}


	public void setSiftScore(String siftScore) {
		this.siftScore = checkNull(siftScore);
	}


	public String getSiftPred() {
		return siftPred;
	}


	public void setSiftPred(String siftPred) {
		this.siftPred = checkNull(siftPred);
	}


	public String getPolyPhenScore() {
		return polyPhenScore;
	}


	public void setPolyPhenScore(String polyPhenScore) {
		this.polyPhenScore = checkNull(polyPhenScore);
	}


	public String getPolyphenPred() {
		return polyphenPred;
	}


	public void setPolyphenPred(String polyphenPred) {
		this.polyphenPred = checkNull(polyphenPred);
	}


	public String getFathmmScore() {
		return fathmmScore;
	}


	public void setFathmmScore(String fathmmScore) {
		this.fathmmScore = checkNull(fathmmScore);
	}


	public String getFathmmPred() {
		return fathmmPred;
	}


	public void setFathmmPred(String fathmmPred) {
		this.fathmmPred = checkNull(fathmmPred);
	}


	public String getMetalrScore() {
		return metalrScore;
	}


	public void setMetalrScore(String metalrScore) {
		this.metalrScore = checkNull(metalrScore);
	}


	public String getMetalrPred() {
		return metalrPred;
	}


	public void setMetalrPred(String metalrPred) {
		this.metalrPred = checkNull(metalrPred);
	}


	public String getMetasvmScore() {
		return metasvmScore;
	}


	public void setMetasvmScore(String metasvmScore) {
		this.metasvmScore = checkNull(metasvmScore);
	}


	public String getMetasvmPred() {
		return metasvmPred;
	}


	public void setMetasvmPred(String metasvmPred) {
		this.metasvmPred = checkNull(metasvmPred);
	}


	public String getRevelScore() {
		return revelScore;
	}


	public void setRevelScore(String revelScore) {
		this.revelScore = checkNull(revelScore);
	}


	public String getRevelPred() {
		return revelPred;
	}


	public void setRevelPred(String revelPred) {
		this.revelPred = checkNull(revelPred);
	}


	public String getCaddScore() {
		return caddScore;
	}


	public void setCaddScore(String caddScore) {
		this.caddScore = checkNull(caddScore);
	}


	public String getCaddPred() {
		return caddPred;
	}


	public void setCaddPred(String caddPred) {
		this.caddPred = checkNull(caddPred);
	}


	public String getSSPred15() {
		return ssPred15;
	}


	public void setSSPred15(String ssPred15) {
		this.ssPred15 = checkNull(ssPred15);
	}


	public String getSSPred45() {
		return ssPred45;
	}


	public void setSSPred45(String ssPred45) {
		this.ssPred45 = checkNull(ssPred45);
	}


	public String getAllSSPred() {
		return allSSPred;
	}


	public void setAllSSPred(String allSSPred) {
		this.allSSPred = checkNull(allSSPred);
	}


	public String getSSPred15Dec() {
		return ssPred15Dec;
	}


	public void setSSPred15Dec(String ssPred15Dec) {
		this.ssPred15Dec = checkNull(ssPred15Dec);
	}


	public String getSSPred45Dec() {
		return ssPred45Dec;
	}


	public void setSSPred45Dec(String ssPred45Dec) {
		this.ssPred45Dec = checkNull(ssPred45Dec);
	}


	public String getGnomadAll() {
		return gnomadAll;
	}


	public void setGnomadAll(String gnomadAll) {
		this.gnomadAll = checkNull(gnomadAll);
	}


	public String getGnomadNfe() {
		return gnomadNfe;
	}


	public void setGnomadNfe(String gnomadNfe) {
		this.gnomadNfe = checkNull(gnomadNfe);
	}


	public String getGnomadAfr() {
		return gnomadAfr;
	}


	public void setGnomadAfr(String gnomadAfr) {
		this.gnomadAfr = checkNull(gnomadAfr);
	}


	public String getGnomadEas() {
		return gnomadEas;
	}


	public void setGnomadEas(String gnomadEas) {
		this.gnomadEas = checkNull(gnomadEas);
	}


	public String getGnomadSas() {
		return gnomadSas;
	}


	public void setGnomadSas(String gnomadSas) {
		this.gnomadSas = checkNull(gnomadSas);
	}


	public String getStart() {
		return start;
	}


	public void setStart(String start) {
		this.start = checkNull(start);
	}


	public String getEnd() {
		return end;
	}


	public void setEnd(String end) {
		this.end = checkNull(end);
	}


	public String getChr() {
		return chr;
	}


	public void setChr(String chr) {
		this.chr = checkNull(chr);
	}


	public String getImpactSeverity() {
		return impactSeverity;
	}


	public void setImpactSeverity(String impactSeverity) {
		this.impactSeverity = checkNull(impactSeverity);
	}


	public String getImpact() {
		return impact;
	}


	public void setImpact(String impact) {
		this.impact = checkNull(impact);
	}


	public String getVarType() {
		return varType;
	}


	public void setVarType(String varType) {
		this.varType = checkNull(varType);
	}


	public String getCodingEffect() {
		return codingEffect;
	}


	public void setCodingEffect(String codingEffect) {
		this.codingEffect = checkNull(codingEffect);
	}


	public String getExon() {
		return exon;
	}


	public void setExon(String exon) {
		this.exon = checkNull(exon);
	}


	public String getIntron() {
		return intron;
	}


	public void setIntron(String intron) {
		this.intron = checkNull(intron);
	}


	public String getLocalSpliceEffect() {
		return localSpliceEffect;
	}


	public void setLocalSpliceEffect(String localSpliceEffect) {
		this.localSpliceEffect = checkNull(localSpliceEffect);
	}


	public String getIsConserved() {
		return isConserved;
	}


	public void setIsConserved(String isConserved) {
		this.isConserved = checkNull(isConserved);
	}


	public String getPubmed() {
		return pubmed;
	}


	public void setPubmed(String pubmed) {
		this.pubmed = checkNull(pubmed);
	}


	public String getRmsk() {
		return rmsk;
	}


	public void setRmsk(String rmsk) {
		this.rmsk = checkNull(rmsk);
	}

	public Map<String, GtData> getGtInfo() {
		return gtInfo;
	}


	public void setGtInfo(Map<String, GtData> gtInfo) {
		this.gtInfo = gtInfo;
	}



	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/*
	 * data from OMIM DB
	 */
	

	public int getAr() {
		return ar;
	}

	public int getAd() {
		return ad;
	}

	public int getXlr() {
		return xlr;
	}

	public int getXld() {
		return xld;
	}
	
	public String getOmimPhenotypes() {
		return omimPhenotypes;
	}

    public String getFullMoiAsString () {
    	List<String> fullMoiList = new LinkedList<String>();    	
    	
    	if (ad == 1)
    		fullMoiList.add("AD");
    	if (ar == 1)
    		fullMoiList.add("AR");
    	if (xlr == 1)
    		fullMoiList.add("XLR");
    	if (xld == 1)
    		fullMoiList.add("XLD");
    	
    	return String.join(", ", fullMoiList);
    }
    
	public String getOmimGeneId() {
		return omimGeneId;
	}

	public String getOmimPhenoId() {
		return omimPhenoId;
	}




	/*
	 * Data from CCDS DB
	 */
	public Integer getTransLen() {
		if (transLen != null)
			return transLen;
		else 
			return 0;
	}
	
	/*
	 * Data from DBnsfp
	 */

	public String getRefSeqId() {
		return refSeqId;
	}



	/*
	 * Own calculations
	 */
	
	public Integer getGeneMultiplyer() {
		if (transLen != null)
			return transLen / 250;
		else 
			return 0;
	}








	public class GtData {
		
		
		private String gtDepth;
		private String gtType;
		
		public String getGtDepth() {
			return gtDepth;
		}

		public void setGtDepth(String gtDepth) {
			this.gtDepth = gtDepth;
		}

		public String getGtType() {
			return gtType;
		}

		public void setGtType(String gtType) {
			this.gtType = gtType;
		}
	}
    
	

	
	
	
}
