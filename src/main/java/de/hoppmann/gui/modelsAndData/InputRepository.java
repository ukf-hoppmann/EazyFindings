/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * @author hoppmann
 *	
 *	This class holds the input files read in
 */
public class InputRepository {
	
	
	
	private List<String> header = new LinkedList<String>();
//	private List<TableData> rowData = new ArrayList<TableData>();
	private List<TableDataNew> rowData = new ArrayList<TableDataNew>();
	private Map<String, Integer> headerMap;
	
	private static InputRepository instance; 
	
	
	
	private InputRepository () {}
	
	public static synchronized InputRepository getInstance () {
		
		 if (InputRepository.instance == null) {
			 InputRepository.instance = new InputRepository();
		 }
		 
		 return instance;
		
	}
	
	
		
	
	
	
	private void createHeaderMap () {
		
		headerMap = new HashMap<String, Integer>();
		
		if (header != null && header.size() > 0) {
			
			for (int i = 0; i < header.size(); i++) {

				headerMap.put(header.get(i), i);
				
			}
		}
	}
	
	
	
	
	public List<String> getHeader() {
		return header;
	}
	
	public void setHeader(List<String> header) {
		this.header = header;
	}

	public Map<String, Integer> getHeaderMap() {
		createHeaderMap();
		return headerMap;
	}

	public List<TableDataNew> getRowData() {
		return rowData;
	}

	public void setRowData(List<TableDataNew> rowData) {
		this.rowData = rowData;
	}


	
	
	
	
	
		
	
	

}
