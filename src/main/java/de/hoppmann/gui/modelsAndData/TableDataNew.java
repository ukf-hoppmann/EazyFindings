package de.hoppmann.gui.modelsAndData;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;

public class TableDataNew {



	private String evidences;
	private String numberOfEvidences;
	private Boolean keep = true;
	private Boolean isSelected = false;
	private String notes = "";
	
	private Map<String, GtData> gtInfo = new HashMap<String, TableDataNew.GtData>();
	
	private String gene= "";
	private String omim = "";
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
	private String start= "";
	private String end= "";
	private String chr= "";
	private String impactSeverity= "";
	private String impact= "";
	private String varType= "";
	private String codingEffect= "";
	private String exon= "";
	private String intron= "";
	private String transLen= "";
	private String localSpliceEffect= "";
	private String rmsk= "";
	private String isConserved= "";
	private String pubmed= "";
	
	
	private int ar = 0;
	private int ad = 0;
	private int xlr = 0;
	private int xld = 0;

	
	
	
	
	
	
	public String get(String varName) {
		
		switch (varName) {
		case "Gene" :
			return gene;
			
		case "OMIM" :
			return omim;
			
		case "ACMG" :
			return acmg;
			
		case "gNomen" :
			return gNomen;
			
		case "cNomen" :
			return cNomen;
			
		case "pNomen" :
			return pNomen;
			
		case "rsId" :
			return rsId;
			
		case "clinVar ClinSignifs" :
			return clinVarClinSignifs;
			
		case "clinVar Phenotypes" :
			return clinVarPhenotypes;
			
		case "Percent Damaging Predictions" :
			return percentDamagingPredictions;
			
		case "totalPredictions" :
			return totalPredictions;
			
		case "damagingPredictions" :
			return damagingPredictions;
			
		case "siftScore" :
			return siftScore;
			
		case "siftPred" :
			return siftPred;
			
		case "polyPhenScore" :
			return polyPhenScore;
			
		case "polyphenPred" :
			return polyphenPred;
			
		case "fathmmScore" :
			return fathmmScore;
			
		case "fathmmPred" :
			return fathmmPred;
			
		case "metalrScore" :
			return metalrScore;
			
		case "metalrPred" :
			return metalrPred;
			
		case "metasvmScore" :
			return metasvmScore;
			
		case "metasvmPred" :
			return metasvmPred;
			
		case "revelScore" :
			return revelScore;
			
		case "revelPred" :
			return revelPred;
			
		case "caddScore" :
			return caddScore;
			
		case "caddPred" :
			return caddPred;
			
		case "ssPred15" :
			return ssPred15;
			
		case "ssPred45" :
			return ssPred45;
			
		case "allSSPred" :
			return allSSPred;
			
		case "ssPred15Dec" :
			return ssPred15Dec;
			
		case "ssPred45Dec" :
			return ssPred45Dec;

		case "gnomadAll" :
			return gnomadAll;
		
		case "gnomadNfe" :
			return gnomadNfe;

		case "gnomadAfr" :
			return gnomadAfr;
		
		case "gnomadEas" :
			return gnomadEas;

		case "gnomadSas" :
			return gnomadSas;
		
		case "start" :
			return start;

		case "end" :
			return end;
		
		case "chr" :
			return chr;

		case "impactSeverity" :
			return impactSeverity;
		
		case "impact" :
			return impact;

		case "varType" :
			return varType;
			
		case "codingEffect" :
			return codingEffect;

		case "exon" :
			return exon;
		
		case "intron" :
			return intron;

		case "transLen" :
			return transLen;
		
		case "localSpliceEffect" :
			return localSpliceEffect;

		case "rmsk" :
			return rmsk;
		
		case "isConserved" :
			return isConserved;

		case "pubmed" :
			return pubmed;
		
		case "ar" :
			return String.valueOf(ar);

		case "ad" :
			return String.valueOf(ad);

		case "xlr" :
			return String.valueOf(xlr);

		case "xld" :
			return String.valueOf(xld);
		
		}
		
		return "";
		
		
		
	}
	
	
	
	
    private boolean checkForNotes() {
    	if (notes.isEmpty() || notes.equals("")) {
    		return false;
    	} else {
    		return true;
    	}
    	
    }

    
    
    private void getOmimData () {
    	
    	GeneInfoDB geneInfoDb = DbConnectionHolder.getGeneInfoDB();
    	Set<String> geneSet = new HashSet<String>(Arrays.asList(gene.split(",")));
    	List<String> omimPhenoList = new LinkedList<String>();
    	for (String curGene : geneSet) {
    		List<de.hoppmann.databases.geneInfoDB.OMIM> omimList = geneInfoDb.getOmimInfoByGene(curGene);
    		for (de.hoppmann.databases.geneInfoDB.OMIM curOmim : omimList) {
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
    		}
    	}
    	omim = String.join(";", omimPhenoList);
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
		getOmimData();
	}


	public String getOMIM() {
		return omim;
	}


	public void setOMIM(String oMIM) {
		omim = oMIM;
	}


	public String getACMG() {
		return acmg;
	}


	public void setACMG(String aCMG) {
		acmg = aCMG;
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
		return ssPred15;
	}


	public void setSSPred15(String sSPred15) {
		ssPred15 = sSPred15;
	}


	public String getSSPred45() {
		return ssPred45;
	}


	public void setSSPred45(String sSPred45) {
		ssPred45 = sSPred45;
	}


	public String getAllSSPred() {
		return allSSPred;
	}


	public void setAllSSPred(String allSSPred) {
		this.allSSPred = allSSPred;
	}


	public String getSSPred15Dec() {
		return ssPred15Dec;
	}


	public void setSSPred15Dec(String sSPred15Dec) {
		ssPred15Dec = sSPred15Dec;
	}


	public String getSSPred45Dec() {
		return ssPred45Dec;
	}


	public void setSSPred45Dec(String sSPred45Dec) {
		ssPred45Dec = sSPred45Dec;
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

	public Map<String, GtData> getGtInfo() {
		return gtInfo;
	}


	public void setGtInfo(Map<String, GtData> gtInfo) {
		this.gtInfo = gtInfo;
	}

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
