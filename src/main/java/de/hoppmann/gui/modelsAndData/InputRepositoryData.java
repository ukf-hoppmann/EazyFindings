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

		
		
		
		switch (varName) {
		
		case HeaderNaming.GENE: return annotations.getGeneName();
		case HeaderNaming.ACMG: return annotations.getAcmg();
		case HeaderNaming.GNOMEN: return annotations.getgNomen();
		case HeaderNaming.CNOMEN: return annotations.getcNomen();
		case HeaderNaming.PNOMEN: return annotations.getpNomen();
		case HeaderNaming.RSID: return annotations.getRsId();
		case HeaderNaming.CLINVAR_CLINSIGNIFS: return annotations.getClinVarSignificance();
		case HeaderNaming.CLINVAR_PHENOTYPES: return annotations.getClinVarPhenotypes();
		case HeaderNaming.PERCENT_DAMAGING_PREDICTIONS: return String.valueOf(annotations.getPercentDamagingPredictions());
		case HeaderNaming.TOTAL_PREDICTIONS: return String.valueOf(annotations.getTotalVariantPredictions());
		case HeaderNaming.DAMAGING_PREDICTIONS: return String.valueOf(annotations.getDamagingVariantsPredictions());
		case HeaderNaming.SIFT_SCORE: return String.valueOf(annotations.getSiftScore());
		case HeaderNaming.SIFT_PRED: return annotations.getSiftPred();
		case HeaderNaming.POLYPHEN_SCORE: return String.valueOf(annotations.getPolyPhenScore());
		case HeaderNaming.POLYPHEN_PRED: return annotations.getPolyPhenPred();
		case HeaderNaming.FATHMM_SCORE: return String.valueOf(annotations.getFathmmScore());
		case HeaderNaming.FATHMM_PRED: return annotations.getFathmmPred();
		case HeaderNaming.METALR_SCORE: return String.valueOf(annotations.getMetaLrScore());
		case HeaderNaming.METALR_PRED: return annotations.getMetaLrPred();
		case HeaderNaming.METASVM_SCORE: return String.valueOf(annotations.getMetaSvmScore());
		case HeaderNaming.METASVM_PRED: return annotations.getMetaSvmPred();
		case HeaderNaming.REVEL_SCORE: return String.valueOf(annotations.getRevelScore());
		case HeaderNaming.REVEL_PRED: return annotations.getRevelPred();
		case HeaderNaming.CADD_SCORE: return String.valueOf(annotations.getCaddScaledScore());
		case HeaderNaming.CADD_PRED: return annotations.getCaddPred();
		case HeaderNaming.SS_PRED_15: return String.valueOf(annotations.getSsPred15());
		case HeaderNaming.SS_PRED_45: return String.valueOf(annotations.getSsPred45());
		case HeaderNaming.ALL_SS_PRED: return String.valueOf(annotations.getAllSSPredictions());
		case HeaderNaming.SS_PRED_15_DEC: return String.valueOf(annotations.getSsPred15Dec());
		case HeaderNaming.SS_PRED_45_DEC: return String.valueOf(annotations.getSsPred45Dec());
		case HeaderNaming.GNOMAD_ALL: return String.valueOf(annotations.getGnomadAltFreqAll());
		case HeaderNaming.GNOMAD_NFE: return String.valueOf(annotations.getGnomadAltFreqNfe());
		case HeaderNaming.GNOMAD_AFR: return String.valueOf(annotations.getGnomadAltFreqAfr());
		case HeaderNaming.GNOMAD_EAS: return String.valueOf(annotations.getGnomadAltFreqEas());
		case HeaderNaming.GNOMAD_SAS: return String.valueOf(annotations.getGnomadAltFreqSas());
		case HeaderNaming.GNOMAD_HET_COUNT: return String.valueOf(annotations.getGnomadHetCount());
		case HeaderNaming.GNOMAD_HOM_COUNT: return String.valueOf(annotations.getGnomadHomCount());
		case HeaderNaming.START: return String.valueOf(annotations.getAnnotationId().getStart());
		case HeaderNaming.END: return String.valueOf(annotations.getAnnotationId().getStop());
		case HeaderNaming.CHR: return annotations.getAnnotationId().getChr();
		case HeaderNaming.REF: return annotations.getAnnotationId().getRef();
		case HeaderNaming.ALT: return annotations.getAnnotationId().getAlt();
		case HeaderNaming.IMPACT_SEVERITY: return annotations.getImpactSeverity();
		case HeaderNaming.IMPACT: return annotations.getImpact();
		case HeaderNaming.CODING_EFFECT: return annotations.getCodingEffect();
		case HeaderNaming.EXON: return annotations.getExon();
		case HeaderNaming.INTRON: return annotations.getIntron();
		case HeaderNaming.TRANSCRIPT_LENGTH: return String.valueOf(transLen);
		case HeaderNaming.LOCAL_SPLICE_EFFECT: return annotations.getLocalSpliceEffect();
		case HeaderNaming.RMSK: return annotations.getRmsk();
		case HeaderNaming.IS_CONSERVED: return annotations.getIsConserved();
		case HeaderNaming.PUBMED: return annotations.getPubmedId();
		case HeaderNaming.AR: return String.valueOf(AR);
		case HeaderNaming.AD: return String.valueOf(AD);
		case HeaderNaming.XLR: return String.valueOf(XLR);
		case HeaderNaming.XLD: return String.valueOf(XLD);
		case HeaderNaming.OMIM_GENE_ID: return omimGeneId;
		case HeaderNaming.OMIM_PHENOTYPES: return omimPhenotypes;
		case HeaderNaming.OMIM_PHENO_ID: return omimPhenoId;
		case HeaderNaming.REFSEQ_ID: return String.valueOf(refSeqId);
		case HeaderNaming.EVIDENCE_SCORE: return String.valueOf(evidenceScore);
		case HeaderNaming.EVIDENCE: return evidences;
		default: return "";

		
		}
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
