/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import de.hoppmann.databases.dataDB.config.ConfigDB;

/**
 *
 * @author hoppmann
 * 
 *         Reading the input file and storing it in the corresponding bean
 */

public class OpenFile {

	
	
	
	
	
	
	public OpenFile(File fileIn) {
	
		readInFile(fileIn);
		
	}

	
	
	
	private void readInFile (File fileIn) {
		
		String line;
		
		
		try {
			
			BufferedReader br = new BufferedReader(new FileReader(fileIn));
			boolean isHeader = true;
			
			
			while ((line = br.readLine()) != null) {
				
				String delim = "\t";
				if (ConfigDB.getInstance().getUser().getInputFileDelimiter() != null) {
					delim = ConfigDB.getInstance().getUser().getInputFileDelimiter();
				}
				
				if (isHeader) {
					
					List<String> header = new LinkedList<String>(Arrays.asList(line.split(delim)));
					
					System.out.println(header);
					
					isHeader = false;
				}
				
			}
			
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		System.out.println("HERE");
		
		
	}
	
	
	
	
	
	
	
	
	
	
//	private void readInFile (File fileIn) {
//		String line;
//
//		try {
//
//			InputRepository inputRepo = InputRepository.getInstance();
//			inputRepo.getHeader().clear();
//			inputRepo.getRowData().clear();
//			
//			BufferedReader br = new BufferedReader(new FileReader(fileIn));
//			boolean isHeader = true;
//			
//			// prepare indeces for EZFindings columns
//			List<Integer> indexesToRemove =  new LinkedList<Integer>();
//			int storeIndex = -1;
//			int notesIndex = -1;
//			int numEvidenceIndex = -1;
//			int evidenceIndex = -1;
//			
//			
//			
//			while ((line = br.readLine()) != null) {
//				
//				String delim = "\t";
//				if (ConfigDB.getInstance().getUser().getInputFileDelimiter() != null) {
//					delim = ConfigDB.getInstance().getUser().getInputFileDelimiter();
//				}
//				
//				
//				if (isHeader) {
//					List<String> header = new LinkedList<String>(Arrays.asList(line.split(delim)));
//					
//					storeIndex = header.indexOf(HeaderNamings.STORE_COL);
//					notesIndex = header.indexOf(HeaderNamings.NOTES_COL);
//					numEvidenceIndex = header.indexOf(HeaderNamings.NUMBER_OF_EVIDENCE_COL);
//					evidenceIndex = header.indexOf(HeaderNamings.EVIDENCE_COL);
//					
//					if(storeIndex != -1)
//						indexesToRemove.add(storeIndex);
//					if (notesIndex != -1)
//						indexesToRemove.add(notesIndex);
//					if (numEvidenceIndex != -1)
//						indexesToRemove.add(numEvidenceIndex);
//					if (evidenceIndex != -1)
//						indexesToRemove.add(evidenceIndex);
//					
//					indexesToRemove.sort(Comparator.reverseOrder());
//					for (int i : indexesToRemove)
//						header.remove(i);
//
//					inputRepo.getHeader().addAll(header);
//					isHeader = false;
//				
//				
//				
//				// read in rest of file
//				} else {
//					
//					LinkedList<String> curLineSplit = new LinkedList<String>(Arrays.asList(line.split(delim)));
//					TableData curRow = new TableData();
//					
//					if (storeIndex != -1)
//						curRow.setSelected(Boolean.parseBoolean(curLineSplit.get(storeIndex)));
//					if (notesIndex != -1)
//						curRow.setNotes(curLineSplit.get(notesIndex));
//
//					
//					for (int i : indexesToRemove)
//						curLineSplit.remove(i);
//					
//					curRow.setInputLine(curLineSplit);
//					
//					inputRepo.getRowData().add(curRow);
//					
//				}
//			}
//
//			br.close();
//			
//		} catch (FileNotFoundException e) {
//			Alert alert = new Alert(AlertType.WARNING);
//			alert.setTitle("File not found");
//			alert.setHeaderText(null);
//			alert.setContentText("File " + fileIn.toString() + " not found!");
//			alert.showAndWait();
//
//		} catch (IOException e) {
//
//			Alert alert = new Alert(AlertType.WARNING);
//			alert.setTitle("ERROR");
//			alert.setHeaderText(null);
//			alert.setContentText("An error occured when opening the file " + fileIn.toString());
//			alert.showAndWait();
//
//		}
//
//
//	}
		

}
