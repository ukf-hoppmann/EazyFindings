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
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;
import de.hoppmann.databases.geneInfoDB.RefSeqCCDS;

public class InputRepositoryData {


	private Map<String, Variant> patIdVariantsMap;
	private Annotation annotations;
	private Integer multiplyer;
	private String evidences;
	private Boolean keep = true;
	private Boolean selected = false;
	private String indexPat;


	private Integer AD = 0;
	private Integer AR = 0;
	private Integer XLD = 0;
	private Integer XLR = 0;
	private String omimPhenotypes;
	private String omimPhenoId;
	private String omimGeneId;


	private Integer transLen = 0;
	private String refSeqId = "";
	private Integer evidenceScore = 0;



	public InputRepositoryData (Map<String, Variant> patIdVariantsMap, Annotation annotations, boolean selected) {
		this.patIdVariantsMap = patIdVariantsMap;
		this.annotations = annotations;
		this.selected = selected;

		retrieveOmimData();
		retrieveCcdsData();
	}



	public InputRepositoryData (Map<String, Variant> patIdVariantsMap, Annotation annotations) {
		this.patIdVariantsMap = patIdVariantsMap;
		this.annotations = annotations;

		retrieveOmimData();
		retrieveCcdsData();

	}

	public InputRepositoryData(String geneName) {
		if (geneName != null) {
			annotations = new Annotation();
			annotations.setGeneName(geneName);

			retrieveOmimData();
			retrieveCcdsData();
		}
	}







	public Boolean hasNotes () {
		boolean hasNotes = false;
		for (String curPat : patIdVariantsMap.keySet()) {
			if (patIdVariantsMap.get(curPat).hasNotes())
				hasNotes = true;
		}
		if (annotations.getAnnotationNotes().hasNotes()) {
			hasNotes = true;
		}
		return hasNotes;
	}




	public Integer getGeneMultiplyer() {
		if (transLen != null)
			return transLen / 250;
		else 
			return 0;
	}






	public String getFullMoiAsString () {
		List<String> fullMoiList = new LinkedList<String>();    	

		if (AD != null && AD == 1)
			fullMoiList.add("AD");
		if (AR != null && AR == 1)
			fullMoiList.add("AR");
		if (XLR != null && XLR == 1)
			fullMoiList.add("XLR");
		if (XLD != null && XLD == 1)
			fullMoiList.add("XLD");

		return String.join(", ", fullMoiList);
	}



	private void retrieveOmimData () {

		GeneInfoDB geneInfoDb = DbConnectionHolder.getInstance().getGeneInfoDB();
		Set<String> geneSet = new HashSet<String>(Arrays.asList(annotations.getGeneName().split(",")));
		List<String> omimPhenoList = new LinkedList<String>();
		List<String> omimPhenoIdList = new LinkedList<String>();
		List<String> omimGeneIdList = new LinkedList<String>();
		for (String curGene : geneSet) {
			List<OMIM> omimList = geneInfoDb.getOmimInfoByGene(curGene);
			for (OMIM curOmim : omimList) {
				if (curOmim.getAD() == 1)
					AD = 1;
				if (curOmim.getAR() == 1)
					AR = 1;
				if (curOmim.getXLD() == 1)
					XLD = 1;
				if (curOmim.getXLR() == 1)
					XLR = 1;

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
		Set<String> geneSet = new HashSet<String>(Arrays.asList(annotations.getGeneName().split(",")));
		Map<Integer, RefSeqCCDS> geneLengthMap = new HashMap<Integer, RefSeqCCDS>();
		Map<Integer, RefSeqCCDS> hgmdLengthMap = new HashMap<Integer, RefSeqCCDS>();


		for (String curGene : geneSet) {
			List<RefSeqCCDS> ccdsList = geneInfoDB.getRefSeqCcdsInfoByGene(curGene);
			for (RefSeqCCDS curCcds : ccdsList) {
				if (curCcds.getTranscriptLength() != null) {
					geneLengthMap.put(curCcds.getTranscriptLength(), curCcds);
					if (curCcds.getInHgmd()) {
						hgmdLengthMap.put(curCcds.getTranscriptLength(), curCcds);
					}
				}
			}
		}

		if (hgmdLengthMap.keySet().size() > 0) {
			transLen = Collections.max(hgmdLengthMap.keySet());
			refSeqId = hgmdLengthMap.get(transLen).getRefSeqId();
		} else if (geneLengthMap.keySet().size() > 0) {
			transLen = Collections.max(geneLengthMap.keySet());
			refSeqId = geneLengthMap.get(transLen).getRefSeqId();
		}
	}







	public String get(String varName) {


		if (varName.matches(HeaderNaming.GENE))
			return annotations.getGeneName();
		else if (varName.matches(HeaderNaming.ACMG))		
			return annotations.getAcmg();
		else if (varName.matches(HeaderNaming.GNOMEN))		
			return annotations.getgNomen();
		else if (varName.matches(HeaderNaming.CNOMEN))		
			return annotations.getcNomen();
		else if (varName.matches(HeaderNaming.PNOMEN))		
			return annotations.getpNomen();
		else if (varName.matches(HeaderNaming.RSID))		
			return annotations.getRsId();
		else if (varName.matches(HeaderNaming.CLINVAR_CLINSIGNIFS))		
			return annotations.getClinVarSignificance();
		else if (varName.matches(HeaderNaming.CLINVAR_PHENOTYPES))		
			return annotations.getClinVarPhenotypes();
		else if (varName.matches(HeaderNaming.PERCENT_DAMAGING_PREDICTIONS))		
			return String.valueOf(annotations.getPercentDamagingPredictions());
		else if (varName.matches(HeaderNaming.TOTAL_PREDICTIONS))		
			return String.valueOf(annotations.getTotalVariantPredictions());
		else if (varName.matches(HeaderNaming.DAMAGING_PREDICTIONS))		
			return String.valueOf(annotations.getDamagingVariantsPredictions());
		else if (varName.matches(HeaderNaming.SIFT_SCORE))		
			return String.valueOf(annotations.getSiftScore());
		else if (varName.matches(HeaderNaming.SIFT_PRED))		
			return annotations.getSiftPred();
		else if (varName.matches(HeaderNaming.POLYPHEN_SCORE))		
			return String.valueOf(annotations.getPolyPhenScore());
		else if (varName.matches(HeaderNaming.POLYPHEN_PRED))		
			return annotations.getPolyPhenPred();
		else if (varName.matches(HeaderNaming.FATHMM_SCORE))		
			return String.valueOf(annotations.getFathmmScore());
		else if (varName.matches(HeaderNaming.FATHMM_PRED))		
			return annotations.getFathmmPred();
		else if (varName.matches(HeaderNaming.METALR_SCORE))		
			return String.valueOf(annotations.getMetaLrScore());
		else if (varName.matches(HeaderNaming.METALR_PRED))		
			return annotations.getMetaLrPred();
		else if (varName.matches(HeaderNaming.METASVM_SCORE))		
			return String.valueOf(annotations.getMetaSvmScore());
		else if (varName.matches(HeaderNaming.METASVM_PRED))		
			return annotations.getMetaSvmPred();
		else if (varName.matches(HeaderNaming.REVEL_SCORE))		
			return String.valueOf(annotations.getRevelScore());
		else if (varName.matches(HeaderNaming.REVEL_PRED))		
			return annotations.getRevelPred();
		else if (varName.matches(HeaderNaming.CADD_SCORE))		
			return String.valueOf(annotations.getCaddScaledScore());
		else if (varName.matches(HeaderNaming.CADD_PRED))		
			return annotations.getCaddPred();
		else if (varName.matches(HeaderNaming.SS_PRED_15))		
			return String.valueOf(annotations.getSsPred15());
		else if (varName.matches(HeaderNaming.SS_PRED_45))		
			return String.valueOf(annotations.getSsPred45());
		else if (varName.matches(HeaderNaming.ALL_SS_PRED))		
			return String.valueOf(annotations.getAllSSPredictions());
		else if (varName.matches(HeaderNaming.SS_PRED_15_DEC))		
			return String.valueOf(annotations.getSsPred15Dec());
		else if (varName.matches(HeaderNaming.SS_PRED_45_DEC))
			return String.valueOf(annotations.getSsPred45Dec());
		else if (varName.matches(HeaderNaming.GNOMAD_ALL))
			return String.valueOf(annotations.getGnomadAltFreqAll());
		else if (varName.matches(HeaderNaming.GNOMAD_NFE))	
			return String.valueOf(annotations.getGnomadAltFreqNfe());
		else if (varName.matches(HeaderNaming.GNOMAD_AFR))
			return String.valueOf(annotations.getGnomadAltFreqAfr());
		else if (varName.matches(HeaderNaming.GNOMAD_EAS))	
			return String.valueOf(annotations.getGnomadAltFreqEas());
		else if (varName.matches(HeaderNaming.GNOMAD_SAS))
			return String.valueOf(annotations.getGnomadAltFreqSas());
		else if (varName.matches(HeaderNaming.START))	
			return String.valueOf(annotations.getAnnotationId().getStart());
		else if (varName.matches(HeaderNaming.END))
			return String.valueOf(annotations.getAnnotationId().getEnd());
		else if (varName.matches(HeaderNaming.CHR))	
			return annotations.getAnnotationId().getChr();
		else if (varName.matches(HeaderNaming.REF))
			return annotations.getAnnotationId().getRef();
		else if (varName.matches(HeaderNaming.ALT))
			return annotations.getAnnotationId().getAlt();
		else if (varName.matches(HeaderNaming.IMPACT_SEVERITY))
			return annotations.getImpactSeverity();
		else if (varName.matches(HeaderNaming.IMPACT))	
			return annotations.getImpact();
		else if (varName.matches(HeaderNaming.CODING_EFFECT))		
			return annotations.getCodingEffect();
		else if (varName.matches(HeaderNaming.EXON))
			return annotations.getExon();
		else if (varName.matches(HeaderNaming.INTRON))	
			return annotations.getIntron();
		else if (varName.matches(HeaderNaming.TRANSCRIPT_LENGTH))
			return String.valueOf(transLen);
		else if (varName.matches(HeaderNaming.LOCAL_SPLICE_EFFECT))	
			return annotations.getLocalSpliceEffect();
		else if (varName.matches(HeaderNaming.RMSK))
			return annotations.getRmsk();
		else if (varName.matches(HeaderNaming.IS_CONSERVED))	
			return annotations.getIsConserved();
		else if (varName.matches(HeaderNaming.PUBMED))
			return annotations.getPubmedId();
		else if (varName.matches(HeaderNaming.AR))	
			return String.valueOf(AR);
		else if (varName.matches(HeaderNaming.AD))
			return String.valueOf(AD);
		else if (varName.matches(HeaderNaming.XLR))
			return String.valueOf(XLR);
		else if (varName.matches(HeaderNaming.XLD))
			return String.valueOf(XLD);
		else if (varName.matches(HeaderNaming.OMIM_GENE_ID))
			return omimGeneId;
		else if (varName.matches(HeaderNaming.OMIM_PHENOTYPES))
			return omimPhenotypes;
		else if (varName.matches(HeaderNaming.OMIM_PHENO_ID))
			return omimPhenoId;
		else if (varName.matches(HeaderNaming.REFSEQ_ID))
			return String.valueOf(refSeqId);
		else return "";


	}











	public String getIndexPat() {
		return indexPat;
	}

	public void setIndexPat(String indexPat) {
		this.indexPat = indexPat;
	}

	public Boolean getSelected() {
		return selected;
	}

	public void setSelected(Boolean selected) {
		this.selected = selected;
	}

	public Boolean getKeep() {
		return keep;
	}

	public void setKeep(Boolean keep) {
		this.keep = keep;
	}

	public Integer getAD() {
		return AD;
	}

	public void setAD(Integer aD) {
		AD = aD;
	}

	public Integer getAR() {
		return AR;
	}

	public void setAR(Integer aR) {
		AR = aR;
	}

	public Integer getXLD() {
		return XLD;
	}

	public void setXLD(Integer xLD) {
		XLD = xLD;
	}

	public Integer getXLR() {
		return XLR;
	}

	public void setXLR(Integer xLR) {
		XLR = xLR;
	}

	public String getOmimPhenotypes() {
		return omimPhenotypes;
	}

	public void setOmimPhenotypes(String omimPhenotypes) {
		this.omimPhenotypes = omimPhenotypes;
	}

	public String getOmimPhenoId() {
		return omimPhenoId;
	}

	public void setOmimPhenoId(String omimPhenoId) {
		this.omimPhenoId = omimPhenoId;
	}

	public String getOmimGeneId() {
		return omimGeneId;
	}

	public void setOmimGeneId(String omimGeneId) {
		this.omimGeneId = omimGeneId;
	}

	public Integer getTransLen() {
		if (transLen == null) {
			return 0;
		} else {
			return transLen;
		}
	}

	public void setTransLen(Integer transLen) {
		this.transLen = transLen;
	}

	public String getRefSeqId() {
		return refSeqId;
	}

	public void setRefSeqId(String refSeqId) {
		this.refSeqId = refSeqId;
	}

	public Annotation getAnnotation() {
		return annotations;
	}

	public void setAnnotations(Annotation annotations) {
		this.annotations = annotations;
	}

	public Integer getMultiplyer() {
		return multiplyer;
	}

	public void setMultiplyer(Integer multiplyer) {
		this.multiplyer = multiplyer;
	}

	public String getEvidences() {
		return evidences;
	}

	public void setEvidences(String evidences) {
		this.evidences = evidences;
	}

	public Map<String, Variant> getPatIdVariantsMap() {
		return patIdVariantsMap;
	}

	public void setPatIdVariantsMap(Map<String, Variant> patIdVariantsMap) {
		this.patIdVariantsMap = patIdVariantsMap;
	}

	public Integer getEvidenceScore() {
		return evidenceScore;
	}

	public void addEvidenceScore(Integer addInt) {
		evidenceScore = evidenceScore + addInt;
	}

	



}
