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
		allVarList = HeaderNaming.GET_ALL_VAR_LIST();
    	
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

//	public void setPatIds(Set<String> patIds) {
//		this.patIds = patIds;
//	}

	public List<String> getAllVarList() {
		prepareAllVarList();
		return allVarList;
	}
	
	
	
	
	
		
	
	

}
