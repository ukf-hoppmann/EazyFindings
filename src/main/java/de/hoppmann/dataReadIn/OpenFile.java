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
import de.hoppmann.databases.dataDB.variants.Annotations;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.gui.modelsAndData.InputRepository;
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
		inputRepo.getRowDataList().clear();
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
					Variants variant = new Variants();
					Annotations annotations = new Annotations();
					sortToEntity(inputLine, headerMap, variant, annotations);
					inputRepo.addRow(variant, annotations);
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
	
	
	
	
	
	
	private void sortGtEntries (Variants variant, List<String> inputLine, Map<Integer, String> headerMap, int index) {
		
//		String patId = headerMap.get(index).replace("gt_types.", "").replace("gt_depths.", "");
		if (headerMap.get(index).contains("gt_type")) {
			variant.setGtType(Integer.valueOf(inputLine.get(index)));
		} else if (headerMap.get(index).contains("gt_depth")) {
			variant.setGtDepth(Integer.valueOf(inputLine.get(index)));
		}
	}
	
	
	
	
	
	
	
	private void sortToEntity (List<String> inputLine, Map<Integer, String> headerMap, Variants variant, Annotations annotations) {

		for (int index = 0; index < inputLine.size(); index++) {


			if (headerMap.get(index).matches(HeaderNaming.INPUT_CHROM))
				variant.getVariantId().setChr(inputLine.get(index).replace("chr", ""));

			else if (headerMap.get(index).matches(HeaderNaming.INPUT_START))
				variant.getVariantId().setStart(Integer.valueOf(inputLine.get(index)));

			else if (headerMap.get(index).matches(HeaderNaming.INPUT_END))					
				variant.getVariantId().setEnd(Integer.valueOf(inputLine.get(index)));

			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REF))
				variant.getVariantId().setRef(inputLine.get(index));

			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALT))
				variant.getVariantId().setRef((inputLine.get(index)));
			
			
			
			
			
			
			
			//////// NEEDS CHECKS IF STILL WORK
			
			
			eelse if (headerMap.get(index).contains("gt_type") || headerMap.get(index).contains("gt_depth"))
				sortGtEntries (variant, inputLine, headerMap, index);




			
			
	//////// MUSS IN EAZY FINDINGS BERECHNET WERDEN ////////



//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_PRED))					
//					annotations.setSiftPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_PRED))					
//					annotations.setSiftPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_PRED))					
//					annotations.setPolyphenPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_PRED))					
//					annotations.setFathmmPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_PRED))					
//					annotations.setMetalrPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_PRED))
//					annotations.setMetasvmPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE_PRED))					
//					annotations.setRevelPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_PRED))					
//					annotations.setCaddPred(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15DEC))					
//					annotations.setSSPred15Dec(inputLine.get(index));
//				else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45DEC))					
//					annotations.setSSPred45Dec(inputLine.get(index));

			






			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GENE))
				annotations.setGeneName(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ACMG))				
				annotations.setAcmg(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMEN))				
				annotations.setgNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CNOMEN))				
				annotations.setcNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_PNOMEN))				
				annotations.setpNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_RSID))				
				annotations.setRsId(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARCLINSIGNIFS))				
				annotations.setClinVarSIgnificance(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARPHENOTYPES))				
				annotations.setClinVarPhenotypes(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_PERCENTDAMAGINGPREDICTIONS))				
				annotations.setPercentDamagingPredictions(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_TOTALPREDICTIONS))					
				annotations.setTotalVariantPredictions(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_DAMAGINGPREDICTIONS))				
				annotations.setDamagingVariantsPredictions(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_SCORE))
				annotations.setSiftScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_SCORE))					
				annotations.setPolyPhenScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_SCORE))				
				annotations.setFathmmScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_SCORE))				
				annotations.setMetalrScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_SCORE))					
				annotations.setMetaSvmScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE))					
				annotations.setRevelScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_SCORE))
				annotations.setCaddScaledScore(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15))					
				annotations.setSsPred15(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45))					
				annotations.setSsPred45(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALLSSPRED))					
				annotations.setAllSSPredictions(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_ALL))					
				annotations.setGnomadAltFreqAll(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_NFE))					
				annotations.setGnomadAltFreqNfe(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_AFR))					
				annotations.setGnomadAltFreqAfr(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_EAS))					
				annotations.setGnomadAltFreqEas(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMADALTFREQ_SAS))					
				annotations.setGnomadAltFreqSas(Double.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IMPACT_SEVERITY))					
				annotations.setImpactSeverity(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IMPACT))					
				annotations.setImpact(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_VARTYPE))					
				annotations.setVarType(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CODINGEFFECT))					
				annotations.setCodingEffect(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_EXON))					
				annotations.setExon(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_INTRON))					
				annotations.setIntron(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_LOCALSPLICEEFFECT))					
				annotations.setLocalSpliceEffect(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_RMSK))					
				annotations.setRmsk(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_IS_CONSERVED))					
				annotations.setIsConserved(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_PUBMED))					
				annotations.setPubmedId(inputLine.get(index));


		}
	}
	

}
