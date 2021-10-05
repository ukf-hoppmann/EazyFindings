package de.hoppmann.gui.controller.filterView;

public class BasicFilterToolTipText {
	
	
	protected static final String DOM_CHECKBOX_TIP = "Filter in a dominant pattern: Index = HET";
	protected static final String HOM_REC_CHECKBOX_TIP = "Filters in a recessive pattern: Index = HOM_ALT";
	protected static final String COMP_REC_CHECKBOX_TIP = "Filters in a compound recessive pattern: Index = HET in two positions in same gene";
	protected static final String IMPACT_HIGH_CHECKBOX_TIP = "Includes or excludes high impact variants.";
	protected static final String IMPACT_MED_CHECKBOX_TIP = "Includes or excludes medium impact variants.";
	protected static final String IMPACT_LOW_CHECKBOX_TIP = "Includes or excludes low impact variants.";
	protected static final String PANEL_CHECKBOX_TIP = "All genes not included in the panel below are excluded.";
	protected static final String APPLY_MOI_CHECKBOX_TIP = "Includes variants within genes with a mode of inheritance corresponding to the MOI settings or an unknown mode of inheritance.";
	protected static final String APPLY_MOI_STRINGENT_CHECKBOX_TIP = "Excludes also genes with unknown mode of inheritance. ";
	protected static final String DISEASE_CHOICEBOX_TIP = "Disease to choose a panel from.";
	protected static final String PANEL_CHOICEBOX_TIP = "The corresponding panel to the chosen disease. ALL -> list of all genes of chosen disease.";
	
	protected static final String TRIO_CHECKBOX_TIP = "HOM REC:\nindex = 3; pat = 1; mat = 1\n\n" + 
			"COMP HET:\nindex = 1; pat = 1; mat = 0/2\nindex = 1; mat = 1; pat = 0/2\n\n" + 
			"DOM:\nindex = 1 &&\n * Pat == 1 && Mat != 1\n* Pat != 1 && Mat ==1\n * Pat == 0/2 && Mat == 0/2";
	protected static final String IN_OTHER_PATIENTS_CHECKBOX_TIP = "If checked, excludes all variants found in patients other then index \nor father or mother if trio is chosen.";
	protected static final String REMOVE_ARTIFACTS_CHECKBOX_TIP = "If checked, variants that where marked as artifact are removed from table.";
	protected static final String INDEX_CHOICEBOX_TIP = "Column name of the index patient.";
	protected static final String FATHER_CHOICEBOX_TIP = "Column of the father of index patient.";
	protected static final String MOTHER_CHOICEBOX_TIP = "Column of the mother of the index patient.";
	protected static final String PAT_INHERITANCE_CHECKBOX_TIP = "If dominant: Paternal inheritance:\rIndex = 1 && Pat == 1 && Mat == 0/2";
	protected static final String MAT_INHERITANCE_CHECKBOX_TIP = "If dominant: Maternal inheritance:\nIndex == 1 && Mat == 1 && Pat == 0/2";
	protected static final String DE_NOVO_CHECKBOX_TIP = "If dominant: DeNovo variant:\nIndex == 1 && Pat == 0/2 && Mat == 0/2";
	protected static final String PUBLIC_MAF_FIELD_TIP = "Threshold for minor allele frequency in public data";
	protected static final String OWN_MAF_FIELD_TIP = "Threshold for minor allele frequency in own data";
	protected static final String LUP_GENE_FIELD_TIP = "Includes only genes listed.";
	protected static final String READ_DEPTH_FIELD_TIP = "Filter for total read depth. Includes missing read depth, occouring due to non annotated read depth in certain variant caller.";
	protected static final String EXCLUDE_MISSING_DEPTH_TIP = "Excludes readdepth with missing values (-1)";
	protected static final String HOM_REC_DENOVO_TIP = "Includes homocygous variants, where both alleles are deNovo.";
	
	
	
	
	
	

}
