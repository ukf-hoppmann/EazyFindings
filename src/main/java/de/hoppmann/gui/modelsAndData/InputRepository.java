/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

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
    	allVarList.add("gene");
    	allVarList.add("omim");
    	allVarList.add("acmg");
    	allVarList.add("gNomen");
    	allVarList.add("cNomen");
    	allVarList.add("pNomen");
    	allVarList.add("rsId");
    	allVarList.add("clinVarClinSignifs");
    	allVarList.add("clinVarPhenotypes");
    	allVarList.add("percentDamagingPredictions");
    	allVarList.add("totalPredictions");
    	allVarList.add("damagingPredictions");
    	allVarList.add("siftScore");
    	allVarList.add("siftPred");
    	allVarList.add("polyPhenScore");
    	allVarList.add("polyphenPred");
    	allVarList.add("fathmmScore");
    	allVarList.add("fathmmPred");
    	allVarList.add("metalrScore");
    	allVarList.add("metalrPred");
    	allVarList.add("metasvmScore");
    	allVarList.add("metasvmPred");
    	allVarList.add("revelScore");
    	allVarList.add("revelPred");
    	allVarList.add("caddScore");
    	allVarList.add("caddPred");
    	allVarList.add("ssPred15");
    	allVarList.add("ssPred45");
    	allVarList.add("allSSPred");
    	allVarList.add("ssPred15Dec");
    	allVarList.add("ssPred45Dec");
    	allVarList.add("gnomadAll");
    	allVarList.add("gnomadNfe");
    	allVarList.add("gnomadAfr");
    	allVarList.add("gnomadEas");
    	allVarList.add("gnomadSas");
    	allVarList.add("start");
    	allVarList.add("end");
    	allVarList.add("chr");
    	allVarList.add("impactSeverity");
    	allVarList.add("impact");
    	allVarList.add("varType");
    	allVarList.add("codingEffect");
    	allVarList.add("exon");
    	allVarList.add("intron");
    	allVarList.add("transLen");
    	allVarList.add("localSpliceEffect");
    	allVarList.add("rmsk");
    	allVarList.add("isConserved");
    	allVarList.add("pubmed");
    	allVarList.add("ar");
    	allVarList.add("ad");
    	allVarList.add("xlr");
    	allVarList.add("xld");
    	
    	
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
