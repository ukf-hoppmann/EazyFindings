/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import de.hoppmann.dataReadIn.HeaderNaming;

/**
 * @author hoppmann
 *	
 *	This class holds the input files read in
 */
public class InputRepository {
	
	
	
	private List<String> header = new LinkedList<String>();
	private List<String> allVarList = new LinkedList<String>();
	private List<TableData> rowData = new ArrayList<TableData>();
	private Set<String> patIds = new HashSet<String>(); 
	private static InputRepository instance;
	
	
	
	private InputRepository () {}
	
	public static synchronized InputRepository getInstance () {
		
		 if (InputRepository.instance == null) {
			 InputRepository.instance = new InputRepository();
		 }
		 return instance;
		
	}
	
	private void prepareAllVarList() {
		allVarList.clear();
		
    	allVarList.add(HeaderNaming.GENE);
    	allVarList.add(HeaderNaming.OMIM);
    	allVarList.add(HeaderNaming.ACMG);
    	allVarList.add(HeaderNaming.GNOMEN);
    	allVarList.add(HeaderNaming.CNOMEN);
    	allVarList.add(HeaderNaming.PNOMEN);
    	allVarList.add(HeaderNaming.RSID);
    	allVarList.add(HeaderNaming.CLINVAR_CLINSIGNIFS);
    	allVarList.add(HeaderNaming.CLINVAR_PHENOTYPES);
    	allVarList.add(HeaderNaming.PERCENT_DAMAGING_PREDICTIONS);
    	allVarList.add(HeaderNaming.TOTAL_PREDICTIONS);
    	allVarList.add(HeaderNaming.DAMAGING_PREDICTIONS);
    	allVarList.add(HeaderNaming.SIFT_SCORE);
    	allVarList.add(HeaderNaming.SIFT_PRED);
    	allVarList.add(HeaderNaming.POLYPHEN_SCORE);
    	allVarList.add(HeaderNaming.POLYPHEN_PRED);
    	allVarList.add(HeaderNaming.FATHMM_SCORE);
    	allVarList.add(HeaderNaming.FATHMM_PRED);
    	allVarList.add(HeaderNaming.METALR_SCORE);
    	allVarList.add(HeaderNaming.METALR_PRED);
    	allVarList.add(HeaderNaming.METASVM_SCORE);
    	allVarList.add(HeaderNaming.METASVM_PRED);
    	allVarList.add(HeaderNaming.REVEL_SCORE);
    	allVarList.add(HeaderNaming.REVEL_PRED);
    	allVarList.add(HeaderNaming.CADD_SCORE);
    	allVarList.add(HeaderNaming.CADD_PRED);
    	allVarList.add(HeaderNaming.SS_PRED_15);
    	allVarList.add(HeaderNaming.SS_PRED_45);
    	allVarList.add(HeaderNaming.ALL_SS_PRED);
    	allVarList.add(HeaderNaming.SS_PRED_15_DEC);
    	allVarList.add(HeaderNaming.SS_PRED_45_DEC);
    	allVarList.add(HeaderNaming.GNOMAD_ALL);
    	allVarList.add(HeaderNaming.GNOMAD_NFE);
    	allVarList.add(HeaderNaming.GNOMAD_AFR);
    	allVarList.add(HeaderNaming.GNOMAD_EAS);
    	allVarList.add(HeaderNaming.GNOMAD_SAS);
    	allVarList.add(HeaderNaming.START);
    	allVarList.add(HeaderNaming.END);
    	allVarList.add(HeaderNaming.CHR);
    	allVarList.add(HeaderNaming.IMPACT_SEVERITY);
    	allVarList.add(HeaderNaming.IMPACT);
    	allVarList.add(HeaderNaming.VARTYPE);
    	allVarList.add(HeaderNaming.CODING_EFFECT);
    	allVarList.add(HeaderNaming.EXON);
    	allVarList.add(HeaderNaming.INTRON);
    	allVarList.add(HeaderNaming.TRANSCRIPT_LENGTH);
    	allVarList.add(HeaderNaming.LOCAL_SPLICE_EFFECT);
    	allVarList.add(HeaderNaming.RMSK);
    	allVarList.add(HeaderNaming.IS_CONSERVED);
    	allVarList.add(HeaderNaming.PUBMED);
    	allVarList.add(HeaderNaming.AR);
    	allVarList.add(HeaderNaming.AD);
    	allVarList.add(HeaderNaming.XLR);
    	allVarList.add(HeaderNaming.XLD);
    	
    	
    	if (rowData.size() > 0) {
	    	for (String curPat : patIds) {
	    		allVarList.add("gtType " + curPat);
	    		allVarList.add("gtDepth " + curPat);
	    	}
    	}
	}
	
	
	public List<String> getHeader() {
		return header;
	}
	
	public void setHeader(List<String> header) {
		this.header = header;
	}


	public List<TableData> getRowData() {
		return rowData;
	}

	public void setRowData(List<TableData> rowData) {
		this.rowData = rowData;
	}

	public Set<String> getPatIds() {
		return patIds;
	}

	public void setPatIds(Set<String> patIds) {
		this.patIds = patIds;
	}

	public List<String> getAllVarList() {
		prepareAllVarList();
		return allVarList;
	}
	
	
	
	
	
		
	
	

}
