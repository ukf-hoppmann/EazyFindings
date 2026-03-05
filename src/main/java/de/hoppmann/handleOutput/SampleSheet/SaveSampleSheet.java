package de.hoppmann.handleOutput.SampleSheet;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class SaveSampleSheet {
	
	String outString = header + "\n";
	public SaveSampleSheet(String runNumber) {
		prepareOutput(runNumber);
		try {
			save();
		} catch (IOException e) {
			// TODO: handle exception
		}
	}
	
	
	private void prepareOutput(String runNumber) {
		List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunsByRunNumber(runNumber);
		for (RunInfo curRun : runInfoList) {
			String curPat = curRun.getPatientInfo().getFid() + "_" + curRun.getPatientInfo().getIid();
			curPat += ",,,,,";
			curPat += curRun.getBarcode1() + ",";
			curPat += curRun.getBarcode2() + ",,\n";
			outString += curPat;
		}
	}

	
	
	
	private void save() throws IOException {
		
		FileChooser chooser = new FileChooser();
		chooser.setInitialFileName("SampleSheet.csv");
		File fileOut = chooser.showSaveDialog(new Stage());
		if (fileOut != null) {
			BufferedWriter writer = new BufferedWriter(new FileWriter(fileOut));
			writer.write(outString);
			writer.close();
		}
		
	}
	
	
	
	private static String header = "[Header],,,,,,,,\r\n" + 
			"IEMFileVersion,4,,,,,,,\r\n" + 
			"ExperimentName,TestProject,,,,,,,\r\n" + 
			"Date,25.06.2018,,,,,,,\r\n" + 
			"Workflow,GenerateFASTQ,,,,,,,\r\n" + 
			"Application,NextSeq,FASTQ,Only,,,,,\r\n" + 
			"Assay,SureSelectV6,,,,,,,\r\n" + 
			"Description,,,,,,,,\r\n" + 
			"Chemistry,Default,,,,,,,\r\n" + 
			",,,,,,,,\r\n" + 
			"[Reads],,,,,,,,\r\n" + 
			"151,,,,,,,,\r\n" + 
			"151,,,,,,,,\r\n" + 
			",,,,,,,,\r\n" + 
			"[Data],,,,,,,,\r\n" + 
			"Sample_ID,Sample_Name,Sample_Plate,Sample_Well,I7_Index_ID,index,index2,Sample_Project,Description";
	
	

}
