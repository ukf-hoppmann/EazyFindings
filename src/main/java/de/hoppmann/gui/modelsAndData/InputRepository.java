/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.List;

/**
 * @author hoppmann
 *	
 *	This class holds the input files read in
 */
public class InputRepository {
	
	
	
	private List<String> header = new ArrayList<String>();
	private List<TableData> rowData = new ArrayList<TableData>();
	
	
	
	
	
	
	
	
	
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
	
	
	
	
	
		
	
	

}
