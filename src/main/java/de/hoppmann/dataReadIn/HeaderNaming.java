package de.hoppmann.dataReadIn;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public final class HeaderNaming {


	/*
	 * Namings in TableView and Database
	 */

	// own annotations
	public static String STORE = "Store";
	public static String NOTES = "Notes";
	public static String EVIDENCE = "Evidence";
	public static String ARTIFACT = "Artifact";
	public static String OWN_MAF = "Own MAF";
	public static String CAUSAL = "Causal";
	

	// variant defining annotations
	public static String START = "Start";
	public static String END = "End";
	public static String CHR = "Chr";
	public static String REF = "Ref";
	public static String ALT = "alt";
	
	
	// annotations
	public static String GENE = "Gene";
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
	public static String VAR_GS_SCORE = "GS Score";
	public static String WT_VAR_GS_SCORE = "wt GS Score";
	public static String VAR_MAXENT_SCORE = "MaxEnt Score";
	public static String WT_VAR_MAXENT_SCORE = "wt MaxEnt Score";
	public static String VAR_NNS_SCORE = "NNS Score";
	public static String WT_VAR_NNS_SCORE = "wt NNS Score";
	public static String VAR_SSF_SCORE = "SSF Score";
	public static String WT_VAR_SSF_SCORE = "wt NNS Score";
	public static String ALL_SS_PRED = "All SS Pred";
	public static String SS_PRED_15 = "SS Pred 15";
	public static String SS_PRED_45 = "SS Pred 45";
	public static String SS_PRED_15_DEC = "SS Pred 15 Dec";
	public static String SS_PRED_45_DEC = "SS Pred 45 Dec";
	public static String GNOMAD_ALL = "GnomAD All";
	public static String GNOMAD_NFE = "GnomAD NFE";
	public static String GNOMAD_AFR = "GnomAD AFR";
	public static String GNOMAD_EAS = "GnomAD EAS";
	public static String GNOMAD_SAS = "GnomAD SAS";
	public static String IMPACT_SEVERITY = "Impact Severity";
	public static String IMPACT = "Impact";
	public static String VARTYPE = "VarType";
	public static String CODING_EFFECT = "Coding Effect";
	public static String EXON = "Exon";
	public static String INTRON = "Intron";
	public static String LOCAL_SPLICE_EFFECT = "Local Splice Effect";
	public static String RMSK = "RMSK";
	public static String IS_CONSERVED = "Is Conserved";
	public static String PUBMED = "Pubmed";

	
	// header from internal databases
	public static String OMIM_GENE_ID = "OMIM ID";
	public static String OMIM_PHENOTYPES = "OMIM Phenotypes";
	public static String OMIM_PHENO_ID = "OMIM Pheno ID";
	public static String AR = "AR";
	public static String AD = "AD";
	public static String XLR = "XLR";
	public static String XLD = "XLD";
	public static String FULL_OMIM_MOI = "Full Omim MOI";

	public static String REFSEQ_ID = "RefSeq ID";
	public static String TRANSCRIPT_LENGTH = "Transcript Length";


	public static String GENE_MULTIPLYER = "Multiplyer";



	/*
	 * Naming in input Table
	 */

//	// own annotations
//	public static String STORE_COL = "Store";
//	public static String NOTES_COL = "Notes";
//	public static String EVIDENCE_COL = "Evidence";
//	public static String ARTIFACT_COL = "Artifact";
//	public static String CAUSAL_COL = "Causal";
//	public static String OWN_MAF_COL = "Own MAF";
	
	// variant defining annotations
	public static String INPUT_CHROM = "chrom";
	public static String INPUT_START = "start";
	public static String INPUT_END = "end";
	public static String INPUT_REF = "ref";
	public static String INPUT_ALT = "alt";
	
	// annotations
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
	public static String INPUT_REVEL_SCORE = "vep_revel_score";
	public static String INPUT_REVEL_SCORE_PRED = "revel_score_pred";
	public static String INPUT_CADD_SCORE = "cadd_scaled";
	public static String INPUT_CADD_PRED = "cadd_pred";
	public static String INPUT_VAR_GS_SCORE = "alamut_varGSScore";
	public static String INPUT_WT_VAR_GS_SCORE = "alamut_wtGSScore";
	public static String INPUT_VAR_MAXENT_SCORE = "alamut_varMaxEntScore";
	public static String INPUT_WT_VAR_MAXENT_SCORE = "alamut_wtMaxEntScore";
	public static String INPUT_VAR_NNS_SCORE = "alamut_varNNSScore";
	public static String INPUT_WT_VAR_NNS_SCORE = "alamut_wtNNSScore";
	public static String INPUT_VAR_SSF_SCORE = "alamut_varSSFScore";
	public static String INPUT_WT_VAR_SSF_SCORE = "alamut_wtSSFScore";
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



	public static List<String> GET_ALL_VAR_LIST () {
		List<String> ALL_VAR_LIST = new LinkedList<String>();
		
		// own annotations
		ALL_VAR_LIST.add(OWN_MAF);
		ALL_VAR_LIST.add(STORE);
		ALL_VAR_LIST.add(NOTES);
		ALL_VAR_LIST.add(EVIDENCE);
		ALL_VAR_LIST.add(ARTIFACT);
		ALL_VAR_LIST.add(CAUSAL);
		
		// variant defining columns
		ALL_VAR_LIST.add(START);
		ALL_VAR_LIST.add(END);
		ALL_VAR_LIST.add(CHR);
		ALL_VAR_LIST.add(REF);
		ALL_VAR_LIST.add(ALT);

		
		// annotations
		ALL_VAR_LIST.add(GENE);
		ALL_VAR_LIST.add(ACMG);
		ALL_VAR_LIST.add(GNOMEN);
		ALL_VAR_LIST.add(CNOMEN);
		ALL_VAR_LIST.add(PNOMEN);
		ALL_VAR_LIST.add(RSID);
		ALL_VAR_LIST.add(CLINVAR_CLINSIGNIFS);
		ALL_VAR_LIST.add(CLINVAR_PHENOTYPES);
		ALL_VAR_LIST.add(PERCENT_DAMAGING_PREDICTIONS);
		ALL_VAR_LIST.add(TOTAL_PREDICTIONS);
		ALL_VAR_LIST.add(DAMAGING_PREDICTIONS);
		ALL_VAR_LIST.add(SIFT_SCORE);
		ALL_VAR_LIST.add(SIFT_PRED);
		ALL_VAR_LIST.add(POLYPHEN_SCORE);
		ALL_VAR_LIST.add(POLYPHEN_PRED);
		ALL_VAR_LIST.add(FATHMM_SCORE);
		ALL_VAR_LIST.add(FATHMM_PRED);
		ALL_VAR_LIST.add(METALR_SCORE);
		ALL_VAR_LIST.add(METALR_PRED);
		ALL_VAR_LIST.add(METASVM_SCORE);
		ALL_VAR_LIST.add(METASVM_PRED);
		ALL_VAR_LIST.add(REVEL_SCORE);
		ALL_VAR_LIST.add(REVEL_PRED);
		ALL_VAR_LIST.add(CADD_SCORE);
		ALL_VAR_LIST.add(CADD_PRED);
		ALL_VAR_LIST.add(VAR_GS_SCORE);
		ALL_VAR_LIST.add(WT_VAR_GS_SCORE);
		ALL_VAR_LIST.add(VAR_MAXENT_SCORE);
		ALL_VAR_LIST.add(WT_VAR_MAXENT_SCORE);
		ALL_VAR_LIST.add(VAR_NNS_SCORE);
		ALL_VAR_LIST.add(WT_VAR_NNS_SCORE);
		ALL_VAR_LIST.add(VAR_SSF_SCORE);
		ALL_VAR_LIST.add(WT_VAR_SSF_SCORE);
		ALL_VAR_LIST.add(SS_PRED_15);
		ALL_VAR_LIST.add(SS_PRED_45);
		ALL_VAR_LIST.add(ALL_SS_PRED);
		ALL_VAR_LIST.add(SS_PRED_15_DEC);
		ALL_VAR_LIST.add(SS_PRED_45_DEC);
		ALL_VAR_LIST.add(GNOMAD_ALL);
		ALL_VAR_LIST.add(GNOMAD_NFE);
		ALL_VAR_LIST.add(GNOMAD_AFR);
		ALL_VAR_LIST.add(GNOMAD_EAS);
		ALL_VAR_LIST.add(GNOMAD_SAS);
		ALL_VAR_LIST.add(IMPACT_SEVERITY);
		ALL_VAR_LIST.add(IMPACT);
		ALL_VAR_LIST.add(VARTYPE);
		ALL_VAR_LIST.add(CODING_EFFECT);
		ALL_VAR_LIST.add(EXON);
		ALL_VAR_LIST.add(INTRON);
		ALL_VAR_LIST.add(LOCAL_SPLICE_EFFECT);
		ALL_VAR_LIST.add(RMSK);
		ALL_VAR_LIST.add(IS_CONSERVED);
		ALL_VAR_LIST.add(PUBMED);

		
		// header from internal databases
		ALL_VAR_LIST.add(OMIM_GENE_ID);
		ALL_VAR_LIST.add(OMIM_PHENOTYPES);
		ALL_VAR_LIST.add(OMIM_PHENO_ID);
		ALL_VAR_LIST.add(AR);
		ALL_VAR_LIST.add(AD);
		ALL_VAR_LIST.add(XLR);
		ALL_VAR_LIST.add(XLD);
		ALL_VAR_LIST.add(FULL_OMIM_MOI);

		ALL_VAR_LIST.add(TRANSCRIPT_LENGTH);
		ALL_VAR_LIST.add(REFSEQ_ID);

		ALL_VAR_LIST.add(GENE_MULTIPLYER);

		return ALL_VAR_LIST;
	}





	public static Map<String, String> GET_INPUT_TO_TABLE_HEADER_MAP() {
		/*
		 * prepare map mapping input header to header used in tableview
		 */
		Map<String, String> INPUT_TO_TABLE_HEADER_MAP = new HashMap<String, String>();

		// variant defining annotations
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_CHROM, CHR);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_START, START);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_END, END);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_REF, REF);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALT, ALT);
		
		
		// annotations
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GENE, GENE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ACMG, ACMG);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMEN, GNOMEN);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_CNOMEN, CNOMEN);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_PNOMEN, PNOMEN);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_RSID, RSID);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_CLINVARCLINSIGNIFS, CLINVAR_CLINSIGNIFS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_CLINVARPHENOTYPES, CLINVAR_PHENOTYPES);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_PERCENTDAMAGINGPREDICTIONS, PERCENT_DAMAGING_PREDICTIONS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_TOTALPREDICTIONS, TOTAL_PREDICTIONS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_DAMAGINGPREDICTIONS, DAMAGING_PREDICTIONS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SIFT_SCORE, SIFT_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SIFT_PRED, SIFT_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_POLYPHEN_SCORE, POLYPHEN_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_POLYPHEN_PRED, POLYPHEN_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_FATHMM_SCORE, FATHMM_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_FATHMM_PRED, FATHMM_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_METALR_SCORE, METALR_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_METALR_PRED, METALR_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_METASVM_SCORE, METASVM_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_METASVM_PRED, METASVM_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_REVEL_SCORE, REVEL_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_REVEL_SCORE_PRED, REVEL_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_CADD_SCORE, CADD_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_CADD_PRED, CADD_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VAR_GS_SCORE, VAR_GS_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_WT_VAR_GS_SCORE, WT_VAR_GS_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VAR_MAXENT_SCORE, VAR_MAXENT_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_WT_VAR_MAXENT_SCORE, WT_VAR_MAXENT_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VAR_NNS_SCORE, VAR_NNS_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_WT_VAR_NNS_SCORE, WT_VAR_NNS_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VAR_SSF_SCORE, VAR_SSF_SCORE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_WT_VAR_SSF_SCORE, WT_VAR_SSF_SCORE);


		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SSPRED15, SS_PRED_15);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SSPRED45, SS_PRED_45);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALLSSPRED, ALL_SS_PRED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SSPRED15DEC, SS_PRED_15_DEC);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_SSPRED45DEC, SS_PRED_45_DEC);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMADALTFREQ_ALL, GNOMAD_ALL);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMADALTFREQ_NFE, GNOMAD_NFE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMADALTFREQ_AFR, GNOMAD_AFR);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMADALTFREQ_EAS, GNOMAD_EAS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_GNOMADALTFREQ_SAS, GNOMAD_SAS);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_IMPACT_SEVERITY, IMPACT_SEVERITY);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_IMPACT, IMPACT);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_VARTYPE, VARTYPE);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_CODINGEFFECT, CODING_EFFECT);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_EXON, EXON);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_INTRON, INTRON);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_TRANSLEN, TRANSCRIPT_LENGTH);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_ALAMUT_LOCALSPLICEEFFECT, LOCAL_SPLICE_EFFECT);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_RMSK, RMSK);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_IS_CONSERVED, IS_CONSERVED);
		INPUT_TO_TABLE_HEADER_MAP.put(INPUT_VEP_PUBMED, PUBMED);

		return INPUT_TO_TABLE_HEADER_MAP;
	}




	public static Map<String, String> GET_TABLE_TO_INPUT_HEADER_MAP () {
		/*
		 * prepare map mapping table entries to in/putput header
		 */
		Map<String, String> TABLE_TO_INPUT_HEADER_MAP = new HashMap<String, String>();
		
		// variant defining annotations
		TABLE_TO_INPUT_HEADER_MAP.put(CHR, INPUT_CHROM);
		TABLE_TO_INPUT_HEADER_MAP.put(START, INPUT_START);
		TABLE_TO_INPUT_HEADER_MAP.put(END, INPUT_END);
		TABLE_TO_INPUT_HEADER_MAP.put(REF, INPUT_REF);
		TABLE_TO_INPUT_HEADER_MAP.put(ALT, INPUT_ALT);
		
		// annotations
		TABLE_TO_INPUT_HEADER_MAP.put(GENE, INPUT_ALAMUT_GENE);
		TABLE_TO_INPUT_HEADER_MAP.put(ACMG, INPUT_ACMG);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMEN, INPUT_ALAMUT_GNOMEN);
		TABLE_TO_INPUT_HEADER_MAP.put(CNOMEN, INPUT_ALAMUT_CNOMEN);
		TABLE_TO_INPUT_HEADER_MAP.put(PNOMEN, INPUT_ALAMUT_PNOMEN);
		TABLE_TO_INPUT_HEADER_MAP.put(RSID, INPUT_ALAMUT_RSID);
		TABLE_TO_INPUT_HEADER_MAP.put(CLINVAR_CLINSIGNIFS, INPUT_ALAMUT_CLINVARCLINSIGNIFS);
		TABLE_TO_INPUT_HEADER_MAP.put(CLINVAR_PHENOTYPES, INPUT_ALAMUT_CLINVARPHENOTYPES);
		TABLE_TO_INPUT_HEADER_MAP.put(PERCENT_DAMAGING_PREDICTIONS, INPUT_PERCENTDAMAGINGPREDICTIONS);
		TABLE_TO_INPUT_HEADER_MAP.put(TOTAL_PREDICTIONS, INPUT_TOTALPREDICTIONS);
		TABLE_TO_INPUT_HEADER_MAP.put(DAMAGING_PREDICTIONS, INPUT_DAMAGINGPREDICTIONS);
		TABLE_TO_INPUT_HEADER_MAP.put(SIFT_SCORE, INPUT_SIFT_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(SIFT_PRED, INPUT_SIFT_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(POLYPHEN_SCORE, INPUT_POLYPHEN_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(POLYPHEN_PRED, INPUT_POLYPHEN_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(FATHMM_SCORE, INPUT_VEP_FATHMM_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(FATHMM_PRED, INPUT_VEP_FATHMM_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(METALR_SCORE, INPUT_VEP_METALR_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(METALR_PRED, INPUT_VEP_METALR_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(METASVM_SCORE, INPUT_VEP_METASVM_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(METASVM_PRED, INPUT_VEP_METASVM_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(REVEL_SCORE, INPUT_REVEL_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(REVEL_PRED, INPUT_REVEL_SCORE_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(CADD_SCORE, INPUT_CADD_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(CADD_PRED, INPUT_CADD_PRED);
		TABLE_TO_INPUT_HEADER_MAP.put(VAR_GS_SCORE, INPUT_VAR_GS_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(WT_VAR_GS_SCORE, INPUT_WT_VAR_GS_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(VAR_MAXENT_SCORE, INPUT_VAR_MAXENT_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(WT_VAR_MAXENT_SCORE, INPUT_WT_VAR_MAXENT_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(VAR_NNS_SCORE, INPUT_VAR_NNS_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(WT_VAR_NNS_SCORE, INPUT_WT_VAR_NNS_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(VAR_SSF_SCORE, INPUT_VAR_SSF_SCORE);
		TABLE_TO_INPUT_HEADER_MAP.put(WT_VAR_SSF_SCORE, INPUT_WT_VAR_SSF_SCORE);


		TABLE_TO_INPUT_HEADER_MAP.put(SS_PRED_15, INPUT_SSPRED15);
		TABLE_TO_INPUT_HEADER_MAP.put(SS_PRED_45, INPUT_SSPRED45);
		TABLE_TO_INPUT_HEADER_MAP.put(ALL_SS_PRED, INPUT_ALLSSPRED);
		TABLE_TO_INPUT_HEADER_MAP.put(SS_PRED_15_DEC, INPUT_SSPRED15DEC);
		TABLE_TO_INPUT_HEADER_MAP.put(SS_PRED_45_DEC, INPUT_SSPRED45DEC);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMAD_ALL, INPUT_ALAMUT_GNOMADALTFREQ_ALL);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMAD_NFE, INPUT_ALAMUT_GNOMADALTFREQ_NFE);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMAD_AFR, INPUT_ALAMUT_GNOMADALTFREQ_AFR);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMAD_EAS, INPUT_ALAMUT_GNOMADALTFREQ_EAS);
		TABLE_TO_INPUT_HEADER_MAP.put(GNOMAD_SAS, INPUT_ALAMUT_GNOMADALTFREQ_SAS);
		TABLE_TO_INPUT_HEADER_MAP.put(IMPACT_SEVERITY, INPUT_IMPACT_SEVERITY);
		TABLE_TO_INPUT_HEADER_MAP.put(IMPACT, INPUT_IMPACT);
		TABLE_TO_INPUT_HEADER_MAP.put(VARTYPE, INPUT_ALAMUT_VARTYPE);
		TABLE_TO_INPUT_HEADER_MAP.put(CODING_EFFECT, INPUT_ALAMUT_CODINGEFFECT);
		TABLE_TO_INPUT_HEADER_MAP.put(EXON, INPUT_ALAMUT_EXON);
		TABLE_TO_INPUT_HEADER_MAP.put(INTRON, INPUT_ALAMUT_INTRON);
		TABLE_TO_INPUT_HEADER_MAP.put(TRANSCRIPT_LENGTH, INPUT_ALAMUT_TRANSLEN);
		TABLE_TO_INPUT_HEADER_MAP.put(LOCAL_SPLICE_EFFECT, INPUT_ALAMUT_LOCALSPLICEEFFECT);
		TABLE_TO_INPUT_HEADER_MAP.put(RMSK, INPUT_RMSK);
		TABLE_TO_INPUT_HEADER_MAP.put(IS_CONSERVED, INPUT_IS_CONSERVED);
		TABLE_TO_INPUT_HEADER_MAP.put(PUBMED, INPUT_VEP_PUBMED);

		return TABLE_TO_INPUT_HEADER_MAP;
	}


}
