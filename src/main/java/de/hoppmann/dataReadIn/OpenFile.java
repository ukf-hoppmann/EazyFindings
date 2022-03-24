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
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.Variant;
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




	public OpenFile(File fileIn) {
		InputRepository.getInstance().clear();
		readInFile(fileIn);
	}




	private void readInFile (File fileIn) {

		InputRepository inputRepo = InputRepository.getInstance();
		inputRepo.getRowDataList().clear();
		inputRepo.getInputPatIds().clear();
		inputRepo.setFromDB(false);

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
							inputRepo.getInputPatIds().add(patId);
						}

					}

					isHeader = false;


				} else {
					List <String> inputLine = new LinkedList<String>(Arrays.asList(line.split(delim)));
					Annotation annotations = new Annotation();
					Map<String, Variant> patIdVariantsMap = new HashMap<String, Variant>();
					for (String patId : InputRepository.getInstance().getInputPatIds()) {
						patIdVariantsMap.put(patId, new Variant());
					}
					sortToEntity(inputLine, headerMap, annotations, patIdVariantsMap);
					new CheckSpliceSites(annotations);
					inputRepo.addRow(patIdVariantsMap, annotations);
					
				}
				inputRepo.setFromDB(false);
				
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











	private Double checkDoubelConversion (String input) {
		try {
			return Double.valueOf(input);
		} catch (Exception e) {
			return null;
		}
	}


	private Integer checkIntegerConversion (String input) {
		try {
			Double d = Double.valueOf(input);
			return d.intValue();
		} catch (Exception e) {
			return null;
		}
	}
	


	private void sortGtEntries (Map<String, Variant> patIdVariantMap, List<String> inputLine, Map<Integer, String> headerMap, int index) {

		String patId = headerMap.get(index).replace("gt_types.", "").replace("gt_depths.", "");
		if (headerMap.get(index).contains("gt_type")) {
			patIdVariantMap.get(patId).setGtType(Integer.valueOf(inputLine.get(index)));
		} else if (headerMap.get(index).contains("gt_depth")) {
			patIdVariantMap.get(patId).setGtDepth(Integer.valueOf(inputLine.get(index)));
		}
	}







	private void sortToEntity (List<String> inputLine, Map<Integer, String> headerMap, Annotation annotations, Map<String, Variant> patIdVariantMap) {

		for (int index = 0; index < inputLine.size(); index++) {



			if (headerMap.get(index).contains("gt_type") || headerMap.get(index).contains("gt_depth")) {
				sortGtEntries (patIdVariantMap, inputLine, headerMap, index);
			}





			//////// COULD BE CALCULATED IN EASYFINDINGS ////////



			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_PRED))					
				annotations.setSiftPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_PRED))					
				annotations.setSiftPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_PRED))					
				annotations.setPolyPhenPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_PRED))					
				annotations.setFathmmPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_PRED))					
				annotations.setMetaLrPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_PRED))
				annotations.setMetaSvmPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE_PRED))					
				annotations.setRevelPred(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_PRED))					
				annotations.setCaddPred(inputLine.get(index));
//			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15DEC))					
//				annotations.setSsPred15Dec(checkDoubelConversion(inputLine.get(index)));
//			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45DEC))					
//				annotations.setSsPred45Dec(checkDoubelConversion(inputLine.get(index)));
//			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED15))					
//				annotations.setSsPred15(Integer.valueOf(inputLine.get(index)));
//			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SSPRED45))					
//				annotations.setSsPred45(Integer.valueOf(inputLine.get(index)));
//			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALLSSPRED))					
//				annotations.setAllSSPredictions(Double.valueOf(inputLine.get(index)).intValue());







			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CHROM))
				annotations.getAnnotationId().setChr(inputLine.get(index).replace("chr", ""));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_START))
				annotations.getAnnotationId().setStart(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_END))
				annotations.getAnnotationId().setStop(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REF))
				annotations.getAnnotationId().setRef(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALT))
				annotations.getAnnotationId().setAlt(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GENE))
				annotations.setGeneName(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ACMG))				
				annotations.setAcmg(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ACMG_EVIDENCE))
				annotations.setAcmgEvidence(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMEN))				
				annotations.setgNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CNOMEN))				
				annotations.setcNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_PNOMEN))				
				annotations.setpNomen(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_RSID))				
				annotations.setRsId(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARCLINSIGNIFS))				
				annotations.setClinVarSignificance(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_CLINVARPHENOTYPES))				
				annotations.setClinVarPhenotypes(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_PERCENTDAMAGINGPREDICTIONS))				
				annotations.setPercentDamagingPredictions(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_TOTALPREDICTIONS))					
				annotations.setTotalVariantPredictions(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_DAMAGINGPREDICTIONS))				
				annotations.setDamagingVariantsPredictions(Integer.valueOf(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_SIFT_SCORE))
				annotations.setSiftScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_POLYPHEN_SCORE))					
				annotations.setPolyPhenScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_FATHMM_SCORE))				
				annotations.setFathmmScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METALR_SCORE))				
				annotations.setMetaLrScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VEP_METASVM_SCORE))					
				annotations.setMetaSvmScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_REVEL_SCORE))					
				annotations.setRevelScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_CADD_SCORE))
				annotations.setCaddScaledScore(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VAR_GS_SCORE))
				annotations.setVarGsScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_WT_VAR_GS_SCORE))
				annotations.setWtGsScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VAR_MAXENT_SCORE))
				annotations.setVarMaxEntScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_WT_VAR_MAXENT_SCORE))
				annotations.setWtMaxEntScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VAR_NNS_SCORE))
				annotations.setVarNnsScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_WT_VAR_NNS_SCORE))
				annotations.setWtNnsScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_VAR_SSF_SCORE))
				annotations.setVarSsfScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_WT_VAR_SSF_SCORE))
				annotations.setWtSsfScore(inputLine.get(index));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_ALT_FREQ_ALL))					
				annotations.setGnomadAltFreqAll(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_ALT_FREQ_NFE))					
				annotations.setGnomadAltFreqNfe(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_ALT_FREQ_AFR))					
				annotations.setGnomadAltFreqAfr(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_ALT_FREQ_EAS))					
				annotations.setGnomadAltFreqEas(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_ALT_FREQ_SAS))					
				annotations.setGnomadAltFreqSas(checkDoubelConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_HET_COUNT))
				annotations.setGnomadHetCount(checkIntegerConversion(inputLine.get(index)));
			else if (headerMap.get(index).matches(HeaderNaming.INPUT_ALAMUT_GNOMAD_HOM_COUNT))
				annotations.setGnomadHomCount(checkIntegerConversion(inputLine.get(index)));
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
