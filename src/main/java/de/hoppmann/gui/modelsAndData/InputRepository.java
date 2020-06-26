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

	

	
	
	
	
	
		
	
	

}
