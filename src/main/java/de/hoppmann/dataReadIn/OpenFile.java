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
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.gui.modelsAndData.TableDataNew;

/**
 *
 * @author hoppmann
 * 
 *         Reading the input file and storing it in the corresponding bean
 */

public class OpenFile {

	
	
	
	
	
	
	public OpenFile(File fileIn, Boolean addToDb) {
		if (addToDb) {
			
		} else {
			readInFile(fileIn);
		}
		
	}

	
	
	
	private void readInFile (File fileIn) {
		
		String line;
		
		
		try {
			
			BufferedReader br = new BufferedReader(new FileReader(fileIn));
			boolean isHeader = true;
			
			Map<Integer, String> headerMap = new HashMap<Integer, String>();
			
			while ((line = br.readLine()) != null) {
				
				String delim = "\t";
				if (ConfigDB.getInstance().getUser().getInputFileDelimiter() != null) {
					delim = ConfigDB.getInstance().getUser().getInputFileDelimiter();
				}
				
				if (isHeader) {
					
					List<String> header = new LinkedList<String>(Arrays.asList(line.split(delim)));
					
					
					for (int i=0; i < header.size(); i++) {
						headerMap.put(i, header.get(i).replaceAll("\\s+", ""));
					}
					
					isHeader = false;
					
					
				} else {
					List <String> inputLine = new LinkedList<String>(Arrays.asList(line.split(delim)));
					
					sortToEntity(inputLine, headerMap);
					
					
				}
				
				
				
				
			}
			
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
	
	
	
	
	
	private void sortToEntity (List<String> inputLine, Map<Integer, String> headerMap) {
		TableDataNew tableData = new TableDataNew();
		for (int index = 0; index < inputLine.size(); index++) {
			

			
			switch (headerMap.get(index)) {
			case "chrom":
				tableData.setChr(inputLine.get(index).replace("chr", ""));
				break;

			case "start":
				tableData.setStart(inputLine.get(index));
				break;
				
			case "end":
				tableData.setEnd(inputLine.get(index));
				break;
			
			case "alamut_gene":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "OMIM":
				tableData.setOMIM(inputLine.get(index));
				break;
			
			case "ACMG":
				tableData.setACMG(inputLine.get(index));
				break;
			
			case "alamut_gNomen":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "alamut_cNomen":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "alamut_pNomen":
				tableData.setGene(inputLine.get(index));
				break;
				
			
			case "alamut_rsId":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "alamut_clinVarClinSignifs":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "alamut_clinVarPhenotypes":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "percentDamagingPredictions":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "totalPredictions":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "damagingPredictions":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "sift_pred":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "polyphen_pred":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "vep_fathmm_pred":
				tableData.setGene(inputLine.get(index));
				break;
			
			case "vep_metalr_pred":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "vep_metasvm_pred":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "revel_score_pred":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "cadd_pred":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "SSPred15":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "SSPred45":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "SSPred15Dec":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "SSPred45Dec":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_all":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_nfe":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_afr":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_eas":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_sas":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "impact_severity":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "impact":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_varType":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_codingEffect":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_exon":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_intron":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_transLen":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "alamut_localSpliceEffect":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "is_conserved":
				tableData.setGene(inputLine.get(index));
				break;
				
			case "vep_pubmed":
				tableData.setGene(inputLine.get(index));
				break;
				
			}
			
		}
		
		
		System.out.println(tableData.getChr());
		
		
		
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
