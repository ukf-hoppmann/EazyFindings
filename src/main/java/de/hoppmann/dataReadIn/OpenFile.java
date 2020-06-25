/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package de.hoppmann.dataReadIn;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableDataNew;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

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
		
		InputRepository inputRepo = InputRepository.getInstance();
		inputRepo.getHeader().clear();
		inputRepo.getRowData().clear();
		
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
					Collections.replaceAll(header, "\\s+", "");
					for (int i=0; i < header.size(); i++) {
						headerMap.put(i, header.get(i).replaceAll("\\s+", ""));
					}
					inputRepo.setHeader(header);
					
					isHeader = false;
					
				} else {
					List <String> inputLine = new LinkedList<String>(Arrays.asList(line.split(delim)));
					TableDataNew tableData = sortToEntity(inputLine, headerMap);
					inputRepo.getRowData().add(tableData);
				}
			}

			br.close();
			
			
		} catch (FileNotFoundException e) {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("File not found");
			alert.setHeaderText(null);
			alert.setContentText("File " + fileIn.toString() + " not found!");
			alert.showAndWait();

		} catch (IOException e) {

			Alert alert = new Alert(AlertType.WARNING);
			alert.setTitle("ERROR");
			alert.setHeaderText(null);
			alert.setContentText("An error occured when opening the file " + fileIn.toString());
			alert.showAndWait();

		}

	}
	
	
	
	
	
	
	private TableDataNew sortToEntity (List<String> inputLine, Map<Integer, String> headerMap) {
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
				tableData.setgNomen(inputLine.get(index));
				break;
			
			case "alamut_cNomen":
				tableData.setcNomen(inputLine.get(index));
				break;
			
			case "alamut_pNomen":
				tableData.setpNomen(inputLine.get(index));
				break;
				
			
			case "alamut_rsId":
				tableData.setRsId(inputLine.get(index));
				break;
			
			case "alamut_clinVarClinSignifs":
				tableData.setClinVarClinSignifs(inputLine.get(index));
				break;
			
			case "alamut_clinVarPhenotypes":
				tableData.setClinVarPhenotypes(inputLine.get(index));
				break;
			
			case "percentDamagingPredictions":
				tableData.setPercentDamagingPredictions(inputLine.get(index));
				break;
				
			case "totalPredictions":
				tableData.setTotalPredictions(inputLine.get(index));
				break;
			
			case "damagingPredictions":
				tableData.setDamagingPredictions(inputLine.get(index));
				break;
			
			case "sift_score":
				tableData.setSiftScore(inputLine.get(index));
				break;
				
			case "sift_pred":
				tableData.setSiftPred(inputLine.get(index));
				break;
				
			case "polyphen_score":
				tableData.setPolyPhenScore(inputLine.get(index));
				break;
				
			case "polyphen_pred":
				tableData.setPolyphenPred(inputLine.get(index));
				break;
			
			case "vep_fathmm_score":
				tableData.setFathmmScore(inputLine.get(index));
				break;
				
			case "vep_fathmm_pred":
				tableData.setFathmmPred(inputLine.get(index));
				break;
			
			case "vep_metalr_score":
				tableData.setMetalrScore(inputLine.get(index));
				break;
				
			case "vep_metalr_pred":
				tableData.setMetalrPred(inputLine.get(index));
				break;
				
			case "vep_metasvm_score":
				tableData.setMetasvmScore(inputLine.get(index));
				
			case "vep_metasvm_pred":
				tableData.setMetasvmPred(inputLine.get(index));
				break;
				
			case "revel_score":
				tableData.setRevelScore(inputLine.get(index));
				break;
				
			case "revel_score_pred":
				tableData.setRevelPred(inputLine.get(index));
				break;
				
			case "cadd_score":
				tableData.setRevelScore(inputLine.get(index));
				break;
				
			case "cadd_pred":
				tableData.setCaddPred(inputLine.get(index));
				break;
				
			case "SSPred15":
				tableData.setSSPred15(inputLine.get(index));
				break;
				
			case "SSPred45":
				tableData.setSSPred45(inputLine.get(index));
				break;
				
			case "allSSPred":
				tableData.setAllSSPred(inputLine.get(index));
				break;
				
			case "SSPred15Dec":
				tableData.setSSPred15Dec(inputLine.get(index));
				break;
				
			case "SSPred45Dec":
				tableData.setSSPred45Dec(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_all":
				tableData.setGnomadAll(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_nfe":
				tableData.setGnomadNfe(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_afr":
				tableData.setGnomadAfr(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_eas":
				tableData.setGnomadEas(inputLine.get(index));
				break;
				
			case "alamut_gnomadAltFreq_sas":
				tableData.setGnomadSas(inputLine.get(index));
				break;
				
			case "impact_severity":
				tableData.setImpactSeverity(inputLine.get(index));
				break;
				
			case "impact":
				tableData.setImpact(inputLine.get(index));
				break;
				
			case "alamut_varType":
				tableData.setVarType(inputLine.get(index));
				break;
				
			case "alamut_codingEffect":
				tableData.setCodingEffect(inputLine.get(index));
				break;
				
			case "alamut_exon":
				tableData.setExon(inputLine.get(index));
				break;
				
			case "alamut_intron":
				tableData.setIntron(inputLine.get(index));
				break;
				
			case "alamut_transLen":
				tableData.setTransLen(inputLine.get(index));
				break;
				
			case "alamut_localSpliceEffect":
				tableData.setLocalSpliceEffect(inputLine.get(index));
				break;
				
			case "rmsk":
				tableData.setRmsk(inputLine.get(index));
				break;
				
			case "is_conserved":
				tableData.setIsConserved(inputLine.get(index));
				break;
				
			case "vep_pubmed":
				tableData.setPubmed(inputLine.get(index));
				break;
				
			}
			
		}
		
		return tableData;
		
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
