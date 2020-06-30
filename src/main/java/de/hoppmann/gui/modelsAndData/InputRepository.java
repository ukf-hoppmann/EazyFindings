/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import de.hoppmann.dataReadIn.TableHeaderNaming;

/**
 * @author hoppmann
 *	
 *	This class holds the input files read in
 */
public class InputRepository {
	
	
	
	private List<String> header = new LinkedList<String>();
	private List<String> allVarList = new LinkedList<String>();
	private List<TableDataNew> rowData = new ArrayList<TableDataNew>();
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
		
    	allVarList.add(TableHeaderNaming.GENE);
    	allVarList.add(TableHeaderNaming.OMIM);
    	allVarList.add(TableHeaderNaming.ACMG);
    	allVarList.add(TableHeaderNaming.GNOMEN);
    	allVarList.add(TableHeaderNaming.CNOMEN);
    	allVarList.add(TableHeaderNaming.PNOMEN);
    	allVarList.add(TableHeaderNaming.RSID);
    	allVarList.add(TableHeaderNaming.CLINVAR_CLINSIGNIFS);
    	allVarList.add(TableHeaderNaming.CLINVAR_PHENOTYPES);
    	allVarList.add(TableHeaderNaming.PERCENT_DAMAGING_PREDICTIONS);
    	allVarList.add(TableHeaderNaming.TOTAL_PREDICTIONS);
    	allVarList.add(TableHeaderNaming.DAMAGING_PREDICTIONS);
    	allVarList.add(TableHeaderNaming.SIFT_SCORE);
    	allVarList.add(TableHeaderNaming.SIFT_PRED);
    	allVarList.add(TableHeaderNaming.POLYPHEN_SCORE);
    	allVarList.add(TableHeaderNaming.POLYPHEN_PRED);
    	allVarList.add(TableHeaderNaming.FATHMM_SCORE);
    	allVarList.add(TableHeaderNaming.FATHMM_PRED);
    	allVarList.add(TableHeaderNaming.METALR_SCORE);
    	allVarList.add(TableHeaderNaming.METALR_PRED);
    	allVarList.add(TableHeaderNaming.METASVM_SCORE);
    	allVarList.add(TableHeaderNaming.METASVM_PRED);
    	allVarList.add(TableHeaderNaming.REVEL_SCORE);
    	allVarList.add(TableHeaderNaming.REVEL_PRED);
    	allVarList.add(TableHeaderNaming.CADD_SCORE);
    	allVarList.add(TableHeaderNaming.CADD_PRED);
    	allVarList.add(TableHeaderNaming.SS_PRED_15);
    	allVarList.add(TableHeaderNaming.SS_PRED_45);
    	allVarList.add(TableHeaderNaming.ALL_SS_PRED);
    	allVarList.add(TableHeaderNaming.SS_PRED_15_DEC);
    	allVarList.add(TableHeaderNaming.SS_PRED_45_DEC);
    	allVarList.add(TableHeaderNaming.GNOMAD_ALL);
    	allVarList.add(TableHeaderNaming.GNOMAD_NFE);
    	allVarList.add(TableHeaderNaming.GNOMAD_AFR);
    	allVarList.add(TableHeaderNaming.GNOMAD_EAS);
    	allVarList.add(TableHeaderNaming.GNOMAD_SAS);
    	allVarList.add(TableHeaderNaming.START);
    	allVarList.add(TableHeaderNaming.END);
    	allVarList.add(TableHeaderNaming.CHR);
    	allVarList.add(TableHeaderNaming.IMPACT_SEVERITY);
    	allVarList.add(TableHeaderNaming.IMPACT);
    	allVarList.add(TableHeaderNaming.VARTYPE);
    	allVarList.add(TableHeaderNaming.CODING_EFFECT);
    	allVarList.add(TableHeaderNaming.EXON);
    	allVarList.add(TableHeaderNaming.INTRON);
    	allVarList.add(TableHeaderNaming.TRANSCRIPT_LENGTH);
    	allVarList.add(TableHeaderNaming.LOCAL_SPLICE_EFFECT);
    	allVarList.add(TableHeaderNaming.RMSK);
    	allVarList.add(TableHeaderNaming.IS_CONSERVED);
    	allVarList.add(TableHeaderNaming.PUBMED);
    	allVarList.add(TableHeaderNaming.AR);
    	allVarList.add(TableHeaderNaming.AD);
    	allVarList.add(TableHeaderNaming.XLR);
    	allVarList.add(TableHeaderNaming.XLD);
    	
    	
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


	public List<TableDataNew> getRowData() {
		return rowData;
	}

	public void setRowData(List<TableDataNew> rowData) {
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
