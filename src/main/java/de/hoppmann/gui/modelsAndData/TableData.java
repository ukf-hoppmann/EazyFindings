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
    private String catagory;
    private String catagoryEvidence;
    private Boolean keep = true;
    private Boolean isSelected = false;
    
    
    public TableData(LinkedList<String> inputLine) {
        this.inputLine = inputLine;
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
    
    
    
    
    
    
    
    
    public Boolean isSelected() {
		return isSelected;
	}


	public void setSelected(Boolean isSelected) {
		this.isSelected = isSelected;
	}

    
    public LinkedList<String> getInputLine() {
        return inputLine;
    }

    public void setInputLine(LinkedList<String> inputLine) {
        this.inputLine = inputLine;
    }

    public String getCatagory() {
        return catagory;
    }

    public void setCatagory(String catagory) {
        this.catagory = catagory;
    }

    public String getCatagoryEvidence() {
        return catagoryEvidence;
    }

    public void setCatagoryEvidence(String catagoryEvidence) {
        this.catagoryEvidence = catagoryEvidence;
    }



	/**
	 * @return the keep
	 */
	public Boolean isKeep() {
		return keep;
	}



	/**
	 * @param keep the keep to set
	 */
	public void setKeep(Boolean keep) {
		this.keep = keep;
	}





    
    
    
    
         
    
    
    
    

    


}
