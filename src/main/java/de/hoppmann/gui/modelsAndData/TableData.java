/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.gui.modelsAndData;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;


/**
 *
 * @author hoppmann
 */
public class TableData {

    
   
	
    private LinkedList<String> inputLine;
    private LinkedList<TableDataNew> inputLineEntries;
    private String evidences;
    private String numberOfEvidences;
    private Boolean keep = true;
    private Boolean isSelected = false;
    private String notes = "";
    
    
    
//    public TableData(LinkedList<String> inputLine) {
//        this.inputLine = inputLine;
//    }
    
    
    public TableData(LinkedList<TableDataNew> inputLineEntries) {
    	this.inputLineEntries = inputLineEntries;
    }
    
    
    
    
    
    
    
    
    
    
    public List<String> getSplitEntry(int i, String delim){
        
        List<String> entryList = new LinkedList<>();
        
        if (i >= 0 && i < inputLine.size()) {
            entryList.addAll(Arrays.asList(inputLine.get(i).split(delim)));
        }
        return entryList;
    }
    
    
    public String getEntry(int i) {
    	String entry = "";
    	try {
    		entry = this.inputLine.get(i);
    	} catch (Exception e) {
    	}
    	
    	return entry;
    }
    
    
    
    
    
    private boolean checkForNotes() {
    	if (notes.isEmpty() || notes.equals("")) {
    		return false;
    	} else {
    		return true;
    	}
    	
    }
    
    
    
    
    
    
    
    public Boolean isSelected() {
		return isSelected;
	}


	public void setSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}

    
//    public LinkedList<String> getInputLine() {
//        return inputLine;
//    }
//
//    public void setInputLine(LinkedList<String> inputLine) {
//        this.inputLine = inputLine;
//    }

    public String getEvidences() {
        return evidences;
    }

    public void setEvidences(String catagory) {
        this.evidences = catagory;
    }

	public Boolean isKeep() {
		return keep;
	}

	public void setKeep(Boolean keep) {
		this.keep = keep;
	}

	public String getNumberOfEvidences() {
		return numberOfEvidences;
	}

	public void setNumberOfEvidences(String numberOfEvidences) {
		this.numberOfEvidences = numberOfEvidences;
	}

	public Boolean hasNotes() {
		return checkForNotes();
	}


	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	

	



    
    
    
    
         
    
    
    
    

    


}
