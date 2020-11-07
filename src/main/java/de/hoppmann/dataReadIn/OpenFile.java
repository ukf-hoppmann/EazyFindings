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

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.TableData;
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
		inputRepo.getPatIds().clear();
		
		String line;
		
		
		try {
			
			BufferedReader br = new BufferedReader(new FileReader(fileIn));
			boolean isHeader = true;
			
			Map<Integer, String> headerMap = new HashMap<Integer, String>();
			
			while ((line = br.readLine()) != null) {
				
				String delim = "\t";
				if (DbConnectionHolder.getInstance().getConfigDB().getUser().getInputFileDelimiter() != null) {
					delim = DbConnectionHolder.getInstance().getConfigDB().getUser().getInputFileDelimiter();
				}
				
				if (isHeader) {
					
					List<String> header = new LinkedList<String>(Arrays.asList(line.split(delim)));
					Collections.replaceAll(header, "\\s+", "");
					for (int i=0; i < header.size(); i++) {
						headerMap.put(i, header.get(i).replaceAll("\\s+", ""));
						
						if (header.get(i).contains("gt_types") || header.get(i).contains("gt_depths")) {
							String patId = header.get(i).replace("gt_types.", "").replace("gt_depths.", "");
							inputRepo.getPatIds().add(patId);
						}
						
					}
					inputRepo.setHeader(header);
					
					isHeader = false;
					
					
				} else {
					List <String> inputLine = new LinkedList<String>(Arrays.asList(line.split(delim)));
					TableData tableData = sortToEntity(inputLine, headerMap);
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
	
	
	
	
	
	
	private void sortGtEntries (TableData tableData, List<String> inputLine, Map<Integer, String> headerMap, int index) {
		
		String patId = headerMap.get(index).replace("gt_types.", "").replace("gt_depths.", "");
		if (headerMap.get(index).contains("gt_type")) {
			tableData.addGtType(patId, inputLine.get(index));
		} else if (headerMap.get(index).contains("gt_depth")) {
			tableData.addGtDepth(patId, inputLine.get(index));
		}
	}
	
	
	
	
	
	
	
	private TableData sortToEntity (List<String> inputLine, Map<Integer, String> headerMap) {
		TableData tableData = new TableData();
		for (int index = 0; index < inputLine.size(); index++) {
			

			if (headerMap.get(index).matches(HeaderNaming.INPUT_CHROM))
				tableData.setChr(inputLine.get(index).replace("chr", ""));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_START))
					tableData.setStart(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_END))					
					tableData.setEnd(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REF))
				tableData.setRef(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALT))
				tableData.get(inputLine.get(index));
			
			
			
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GENE))
					tableData.setGene(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ACMG))				
					tableData.setACMG(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMEN))				
					tableData.setgNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CNOMEN))				
					tableData.setcNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_PNOMEN))				
					tableData.setpNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_RSID))				
					tableData.setRsId(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARCLINSIGNIFS))				
					tableData.setClinVarClinSignifs(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARPHENOTYPES))				
					tableData.setClinVarPhenotypes(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_PERCENTDAMAGINGPREDICTIONS))				
					tableData.setPercentDamagingPredictions(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_TOTALPREDICTIONS))					
					tableData.setTotalPredictions(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_DAMAGINGPREDICTIONS))				
					tableData.setDamagingPredictions(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_SCORE))
					tableData.setSiftScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_PRED))					
					tableData.setSiftPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_SCORE))					
					tableData.setPolyPhenScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_PRED))					
					tableData.setPolyphenPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_SCORE))				
					tableData.setFathmmScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_PRED))					
					tableData.setFathmmPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_SCORE))				
					tableData.setMetalrScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_PRED))					
					tableData.setMetalrPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_SCORE))					
					tableData.setMetasvmScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_PRED))
					tableData.setMetasvmPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE))					
					tableData.setRevelScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE_PRED))					
					tableData.setRevelPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_SCORE))
					tableData.setCaddScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_PRED))					
					tableData.setCaddPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15))					
					tableData.setSSPred15(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45))					
					tableData.setSSPred45(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALLSSPRED))					
					tableData.setAllSSPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15DEC))					
					tableData.setSSPred15Dec(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45DEC))					
					tableData.setSSPred45Dec(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_ALL))					
					tableData.setGnomadAll(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_NFE))					
					tableData.setGnomadNfe(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_AFR))					
					tableData.setGnomadAfr(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_EAS))					
					tableData.setGnomadEas(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_SAS))					
					tableData.setGnomadSas(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IMPACT_SEVERITY))					
					tableData.setImpactSeverity(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IMPACT))					
					tableData.setImpact(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_VARTYPE))					
					tableData.setVarType(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CODINGEFFECT))					
					tableData.setCodingEffect(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_EXON))					
					tableData.setExon(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_INTRON))					
					tableData.setIntron(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_LOCALSPLICEEFFECT))					
					tableData.setLocalSpliceEffect(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_RMSK))					
					tableData.setRmsk(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IS_CONSERVED))					
					tableData.setIsConserved(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_PUBMED))					
					tableData.setPubmed(inputLine.get(index));
			else if (headerMap.get(index).contains("gt_type") || headerMap.get(index).contains("gt_depth"))
				sortGtEntries (tableData, inputLine, headerMap, index);
					
		}
		
		return tableData;
		
	}
	

}
