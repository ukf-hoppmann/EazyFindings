package de.hoppmann.dataReadIn;

import java.util.Map;

public final class HeaderNaming {
	
	
	public static Map<String, String> inputToTableHeaderMap;
	public static Map<String, String> tableToInputHeaderMap;
	
	/*
	 * Namings in TableView and Database
	 */
	
	public static String STORE = "Store";
	public static String NOTES = "Notes";
	public static String EVIDENCE = "Evidence";
	public static String GENE = "Gene";
	public static String OMIM = "OMIM";
	public static String ACMG = "ACMG";
	public static String GNOMEN = "gNomen";
	public static String CNOMEN = "cNomen";
	public static String PNOMEN = "pNomen";
	public static String RSID = "rsId";
	public static String CLINVAR_CLINSIGNIFS = "clinVar ClinSignifs";
	public static String CLINVAR_PHENOTYPES = "clinVar Phenotypes";
	public static String PERCENT_DAMAGING_PREDICTIONS = "Percent Damaging Predictions";
	public static String TOTAL_PREDICTIONS = "Total Predictions";
	public static String DAMAGING_PREDICTIONS = "Damaging Predictions";
	public static String SIFT_SCORE = "Sift Score";
	public static String SIFT_PRED = "Sift Pred";
	public static String POLYPHEN_SCORE = "PolyPhen Score";
	public static String POLYPHEN_PRED = "PolyPhen Pred";
	public static String FATHMM_SCORE = "FATHMM Score";
	public static String FATHMM_PRED = "FATHMM Pred";
	public static String METALR_SCORE = "MetaLR Score";
	public static String METALR_PRED = "MetaLR Pred";
	public static String METASVM_SCORE = "MetaSVM Score";
	public static String METASVM_PRED = "MetaSVM Pred";
	public static String REVEL_SCORE = "REVEL Score";
	public static String REVEL_PRED = "REVEL Pred";
	public static String CADD_SCORE = "CADD Score";
	public static String CADD_PRED = "CADD Pred";
	public static String SS_PRED_15 = "SS Pred 15";
	public static String SS_PRED_45 = "SS Pred 45";
	public static String ALL_SS_PRED = "All SS Pred";
	public static String SS_PRED_15_DEC = "SS Pred 15 Dec";
	public static String SS_PRED_45_DEC = "SS Pred 45 Dec";
	public static String GNOMAD_ALL = "GnomAD All";
	public static String GNOMAD_NFE = "GnomAD NFE";
	public static String GNOMAD_AFR = "GnomAD AFR";
	public static String GNOMAD_EAS = "GnomAD EAS";
	public static String GNOMAD_SAS = "GnomAD SAS";
	public static String START = "Start";
	public static String END = "End";
	public static String CHR = "Chr";
	public static String IMPACT_SEVERITY = "Impact Severity";
	public static String IMPACT = "Impact";
	public static String VARTYPE = "VarType";
	public static String CODING_EFFECT = "Coding Effect";
	public static String EXON = "Exon";
	public static String INTRON = "Intron";
	public static String TRANSCRIPT_LENGTH = "Transcript Length";
	public static String LOCAL_SPLICE_EFFECT = "Local Splice Effect";
	public static String RMSK = "RMSK";
	public static String IS_CONSERVED = "Is Conserved";
	public static String PUBMED = "Pubmed";
	public static String AR = "AR";
	public static String AD = "AD";
	public static String XLR = "XLR";
	public static String XLD = "XLD";
	
	
	
	/*
	 * Naming in input Table
	 */
	
	public static String STORE_COL = "Store";
	public static String NOTES_COL = "Notes";
	public static String EVIDENCE_COL = "Evidence";
	public static String INPUT_CHROM = "chrom";
	public static String INPUT_START = "start";
	public static String INPUT_END = "end";
	public static String INPUT_ALAMUT_GENE = "alamut_gene";
	public static String INPUT_ACMG = "ACMG";
	public static String INPUT_ALAMUT_GNOMEN = "alamut_gNomen";
	public static String INPUT_ALAMUT_CNOMEN = "alamut_cNomen";
	public static String INPUT_ALAMUT_PNOMEN = "alamut_pNomen";
	public static String INPUT_ALAMUT_RSID = "alamut_rsId";
	public static String INPUT_ALAMUT_CLINVARCLINSIGNIFS = "alamut_clinVarClinSignifs";
	public static String INPUT_ALAMUT_CLINVARPHENOTYPES = "alamut_clinVarPhenotypes";
	public static String INPUT_PERCENTDAMAGINGPREDICTIONS = "percentDamagingPredictions";
	public static String INPUT_TOTALPREDICTIONS = "totalPredictions";
	public static String INPUT_DAMAGINGPREDICTIONS = "damagingPredictions";
	public static String INPUT_SIFT_SCORE = "sift_score";
	public static String INPUT_SIFT_PRED = "sift_pred";
	public static String INPUT_POLYPHEN_SCORE = "polyphen_score";
	public static String INPUT_POLYPHEN_PRED = "polyphen_pred";
	public static String INPUT_VEP_FATHMM_SCORE = "vep_fathmm_score";
	public static String INPUT_VEP_FATHMM_PRED = "vep_fathmm_pred";
	public static String INPUT_VEP_METALR_SCORE = "vep_metalr_score";
	public static String INPUT_VEP_METALR_PRED = "vep_metalr_pred";
	public static String INPUT_VEP_METASVM_SCORE = "vep_metasvm_score";
	public static String INPUT_VEP_METASVM_PRED = "vep_metasvm_pred";
	public static String INPUT_REVEL_SCORE = "revel_score";
	public static String INPUT_REVEL_SCORE_PRED = "revel_score_pred";
	public static String INPUT_CADD_SCORE = "cadd_score";
	public static String INPUT_CADD_PRED = "cadd_pred";
	public static String INPUT_SSPRED15 = "SSPred15";
	public static String INPUT_SSPRED45 = "SSPred45";
	public static String INPUT_ALLSSPRED = "allSSPred";
	public static String INPUT_SSPRED15DEC = "SSPred15Dec";
	public static String INPUT_SSPRED45DEC = "SSPred45Dec";
	public static String INPUT_ALAMUT_GNOMADALTFREQ_ALL = "alamut_gnomadAltFreq_all";
	public static String INPUT_ALAMUT_GNOMADALTFREQ_NFE = "alamut_gnomadAltFreq_nfe";
	public static String INPUT_ALAMUT_GNOMADALTFREQ_AFR = "alamut_gnomadAltFreq_afr";
	public static String INPUT_ALAMUT_GNOMADALTFREQ_EAS = "alamut_gnomadAltFreq_eas";
	public static String INPUT_ALAMUT_GNOMADALTFREQ_SAS = "alamut_gnomadAltFreq_sas";
	public static String INPUT_IMPACT_SEVERITY = "impact_severity";
	public static String INPUT_IMPACT = "impact";
	public static String INPUT_ALAMUT_VARTYPE = "alamut_varType";
	public static String INPUT_ALAMUT_CODINGEFFECT = "alamut_codingEffect";
	public static String INPUT_ALAMUT_EXON = "alamut_exon";
	public static String INPUT_ALAMUT_INTRON = "alamut_intron";
	public static String INPUT_ALAMUT_TRANSLEN = "alamut_transLen";
	public static String INPUT_ALAMUT_LOCALSPLICEEFFECT = "alamut_localSpliceEffect";
	public static String INPUT_RMSK = "rmsk";
	public static String INPUT_IS_CONSERVED = "is_conserved";
	public static String INPUT_VEP_PUBMED = "vep_pubmed";
	
	
	
	
	public HeaderNaming () {
		
		/*
		 * prepare map mapping input header to header used in tableview
		 */
		inputToTableHeaderMap.put(INPUT_CHROM, CHR);
		inputToTableHeaderMap.put(INPUT_START, START);
		inputToTableHeaderMap.put(INPUT_END, END);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GENE, GENE);
		inputToTableHeaderMap.put(INPUT_ACMG, ACMG);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMEN, GNOMEN);
		inputToTableHeaderMap.put(INPUT_ALAMUT_CNOMEN, CNOMEN);
		inputToTableHeaderMap.put(INPUT_ALAMUT_PNOMEN, PNOMEN);
		inputToTableHeaderMap.put(INPUT_ALAMUT_RSID, RSID);
		inputToTableHeaderMap.put(INPUT_ALAMUT_CLINVARCLINSIGNIFS, CLINVAR_CLINSIGNIFS);
		inputToTableHeaderMap.put(INPUT_ALAMUT_CLINVARPHENOTYPES, CLINVAR_PHENOTYPES);
		inputToTableHeaderMap.put(INPUT_PERCENTDAMAGINGPREDICTIONS, PERCENT_DAMAGING_PREDICTIONS);
		inputToTableHeaderMap.put(INPUT_TOTALPREDICTIONS, TOTAL_PREDICTIONS);
		inputToTableHeaderMap.put(INPUT_DAMAGINGPREDICTIONS, DAMAGING_PREDICTIONS);
		inputToTableHeaderMap.put(INPUT_SIFT_SCORE, SIFT_SCORE);
		inputToTableHeaderMap.put(INPUT_SIFT_PRED, SIFT_PRED);
		inputToTableHeaderMap.put(INPUT_POLYPHEN_SCORE, POLYPHEN_SCORE);
		inputToTableHeaderMap.put(INPUT_POLYPHEN_PRED, POLYPHEN_PRED);
		inputToTableHeaderMap.put(INPUT_VEP_FATHMM_SCORE, FATHMM_SCORE);
		inputToTableHeaderMap.put(INPUT_VEP_FATHMM_PRED, FATHMM_PRED);
		inputToTableHeaderMap.put(INPUT_VEP_METALR_SCORE, METALR_SCORE);
		inputToTableHeaderMap.put(INPUT_VEP_METALR_PRED, METALR_PRED);
		inputToTableHeaderMap.put(INPUT_VEP_METASVM_SCORE, METASVM_SCORE);
		inputToTableHeaderMap.put(INPUT_VEP_METASVM_PRED, METASVM_PRED);
		inputToTableHeaderMap.put(INPUT_REVEL_SCORE, REVEL_SCORE);
		inputToTableHeaderMap.put(INPUT_REVEL_SCORE_PRED, REVEL_PRED);
		inputToTableHeaderMap.put(INPUT_CADD_SCORE, CADD_SCORE);
		inputToTableHeaderMap.put(INPUT_CADD_PRED, CADD_PRED);
		inputToTableHeaderMap.put(INPUT_SSPRED15, SS_PRED_15);
		inputToTableHeaderMap.put(INPUT_SSPRED45, SS_PRED_45);
		inputToTableHeaderMap.put(INPUT_ALLSSPRED, ALL_SS_PRED);
		inputToTableHeaderMap.put(INPUT_SSPRED15DEC, SS_PRED_15_DEC);
		inputToTableHeaderMap.put(INPUT_SSPRED45DEC, SS_PRED_45_DEC);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMADALTFREQ_ALL, GNOMAD_ALL);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMADALTFREQ_NFE, GNOMAD_NFE);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMADALTFREQ_AFR, GNOMAD_AFR);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMADALTFREQ_EAS, GNOMAD_EAS);
		inputToTableHeaderMap.put(INPUT_ALAMUT_GNOMADALTFREQ_SAS, GNOMAD_SAS);
		inputToTableHeaderMap.put(INPUT_IMPACT_SEVERITY, IMPACT_SEVERITY);
		inputToTableHeaderMap.put(INPUT_IMPACT, IMPACT);
		inputToTableHeaderMap.put(INPUT_ALAMUT_VARTYPE, VARTYPE);
		inputToTableHeaderMap.put(INPUT_ALAMUT_CODINGEFFECT, CODING_EFFECT);
		inputToTableHeaderMap.put(INPUT_ALAMUT_EXON, EXON);
		inputToTableHeaderMap.put(INPUT_ALAMUT_INTRON, INTRON);
		inputToTableHeaderMap.put(INPUT_ALAMUT_TRANSLEN, TRANSCRIPT_LENGTH);
		inputToTableHeaderMap.put(INPUT_ALAMUT_LOCALSPLICEEFFECT, LOCAL_SPLICE_EFFECT);
		inputToTableHeaderMap.put(INPUT_RMSK, RMSK);
		inputToTableHeaderMap.put(INPUT_IS_CONSERVED, IS_CONSERVED);
		inputToTableHeaderMap.put(INPUT_VEP_PUBMED, PUBMED);
		
		
		
		
		
		
		/*
		 * prepare map mapping table entries to in/putput header
		 */
		
		tableToInputHeaderMap.put(CHR, INPUT_CHROM);
		tableToInputHeaderMap.put(START, INPUT_START);
		tableToInputHeaderMap.put(END, INPUT_END);
		tableToInputHeaderMap.put(GENE, INPUT_ALAMUT_GENE);
		tableToInputHeaderMap.put(ACMG, INPUT_ACMG);
		tableToInputHeaderMap.put(GNOMEN, INPUT_ALAMUT_GNOMEN);
		tableToInputHeaderMap.put(CNOMEN, INPUT_ALAMUT_CNOMEN);
		tableToInputHeaderMap.put(PNOMEN, INPUT_ALAMUT_PNOMEN);
		tableToInputHeaderMap.put(RSID, INPUT_ALAMUT_RSID);
		tableToInputHeaderMap.put(CLINVAR_CLINSIGNIFS, INPUT_ALAMUT_CLINVARCLINSIGNIFS);
		tableToInputHeaderMap.put(CLINVAR_PHENOTYPES, INPUT_ALAMUT_CLINVARPHENOTYPES);
		tableToInputHeaderMap.put(PERCENT_DAMAGING_PREDICTIONS, INPUT_PERCENTDAMAGINGPREDICTIONS);
		tableToInputHeaderMap.put(TOTAL_PREDICTIONS, INPUT_TOTALPREDICTIONS);
		tableToInputHeaderMap.put(DAMAGING_PREDICTIONS, INPUT_DAMAGINGPREDICTIONS);
		tableToInputHeaderMap.put(SIFT_SCORE, INPUT_SIFT_SCORE);
		tableToInputHeaderMap.put(SIFT_PRED, INPUT_SIFT_PRED);
		tableToInputHeaderMap.put(POLYPHEN_SCORE, INPUT_POLYPHEN_SCORE);
		tableToInputHeaderMap.put(POLYPHEN_PRED, INPUT_POLYPHEN_PRED);
		tableToInputHeaderMap.put(FATHMM_SCORE, INPUT_VEP_FATHMM_SCORE);
		tableToInputHeaderMap.put(FATHMM_PRED, INPUT_VEP_FATHMM_PRED);
		tableToInputHeaderMap.put(METALR_SCORE, INPUT_VEP_METALR_SCORE);
		tableToInputHeaderMap.put(METALR_PRED, INPUT_VEP_METALR_PRED);
		tableToInputHeaderMap.put(METASVM_SCORE, INPUT_VEP_METASVM_SCORE);
		tableToInputHeaderMap.put(METASVM_PRED, INPUT_VEP_METASVM_PRED);
		tableToInputHeaderMap.put(REVEL_SCORE, INPUT_REVEL_SCORE);
		tableToInputHeaderMap.put(REVEL_PRED, INPUT_REVEL_SCORE_PRED);
		tableToInputHeaderMap.put(CADD_SCORE, INPUT_CADD_SCORE);
		tableToInputHeaderMap.put(CADD_PRED, INPUT_CADD_PRED);
		tableToInputHeaderMap.put(SS_PRED_15, INPUT_SSPRED15);
		tableToInputHeaderMap.put(SS_PRED_45, INPUT_SSPRED45);
		tableToInputHeaderMap.put(ALL_SS_PRED, INPUT_ALLSSPRED);
		tableToInputHeaderMap.put(SS_PRED_15_DEC, INPUT_SSPRED15DEC);
		tableToInputHeaderMap.put(SS_PRED_45_DEC, INPUT_SSPRED45DEC);
		tableToInputHeaderMap.put(GNOMAD_ALL, INPUT_ALAMUT_GNOMADALTFREQ_ALL);
		tableToInputHeaderMap.put(GNOMAD_NFE, INPUT_ALAMUT_GNOMADALTFREQ_NFE);
		tableToInputHeaderMap.put(GNOMAD_AFR, INPUT_ALAMUT_GNOMADALTFREQ_AFR);
		tableToInputHeaderMap.put(GNOMAD_EAS, INPUT_ALAMUT_GNOMADALTFREQ_EAS);
		tableToInputHeaderMap.put(GNOMAD_SAS, INPUT_ALAMUT_GNOMADALTFREQ_SAS);
		tableToInputHeaderMap.put(IMPACT_SEVERITY, INPUT_IMPACT_SEVERITY);
		tableToInputHeaderMap.put(IMPACT, INPUT_IMPACT);
		tableToInputHeaderMap.put(VARTYPE, INPUT_ALAMUT_VARTYPE);
		tableToInputHeaderMap.put(CODING_EFFECT, INPUT_ALAMUT_CODINGEFFECT);
		tableToInputHeaderMap.put(EXON, INPUT_ALAMUT_EXON);
		tableToInputHeaderMap.put(INTRON, INPUT_ALAMUT_INTRON);
		tableToInputHeaderMap.put(TRANSCRIPT_LENGTH, INPUT_ALAMUT_TRANSLEN);
		tableToInputHeaderMap.put(LOCAL_SPLICE_EFFECT, INPUT_ALAMUT_LOCALSPLICEEFFECT);
		tableToInputHeaderMap.put(RMSK, INPUT_RMSK);
		tableToInputHeaderMap.put(IS_CONSERVED, INPUT_IS_CONSERVED);
		tableToInputHeaderMap.put(PUBMED, INPUT_VEP_PUBMED);
		
	}
	

}
