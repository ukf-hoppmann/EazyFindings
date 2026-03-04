


package de.hoppmann.handleOutput.SampleSheet;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.LinkedList;
import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class PrepareDragonSampleSheet {
    
  


    // Function to prepare the sample sheet by reading the template, modifying it with actual data, and returning the final content
    public String prepareSampleSheet(File templateFile, String runNumber) {
        String sampleSheet = readTemplate(templateFile);
        sampleSheet = modifyTemplate(sampleSheet, runNumber);
        
        
        return sampleSheet;

    }



    // Function to read the template file and return its content as a string
    public String readTemplate(File fileIn)  {
        System.out.println("Reading template from: " + fileIn.getAbsolutePath());
        String fileContent = "";
        try {
            fileContent = Files.readString(fileIn.toPath(), StandardCharsets.UTF_8);
            
        } catch (Exception e) {
            System.out.println("Failed to read the template file: " + fileIn.getAbsolutePath());
        }

        return fileContent;
    
    }



    // Function to modify the template content by replacing placeholders with actual data
    public String modifyTemplate (String templateContent, String runNumber) {
        
        // Replace the placeholder in the template with the actual BCL converter data
        String modifiedContent = replacePlaceholder(templateContent, "<BCL_CONVERTER_DATA_PLACEHOLDER>", getBCLConverterData(runNumber));

        return modifiedContent;
    }



    // Function to retrieve BCL converter data from the database and format it as a string for insertion into the sample sheet
    public String getBCLConverterData(String runNumber) {
        String outString = "";
        List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunsByRunNumber(runNumber);
        String sep = ",";

        for (RunInfo curRun : runInfoList) {
            LinkedList<String> curPatInfos = new LinkedList<String>();
            curPatInfos.add(curRun.getPatientInfo().getFid() + "_" + curRun.getPatientInfo().getIid());
            curPatInfos.add(curRun.getBarcode1());
            curPatInfos.add(curRun.getBarcode2());
            outString = String.join(sep, curPatInfos);
        }

        return outString;
    }




    // Helper function to replace a placeholder in the template content with the actual data
    private String replacePlaceholder(String templateContent, String placeholder, String replacement) {
        if (!templateContent.contains(placeholder)) {
            throw new IllegalStateException("Placeholder not found: " + placeholder);
        }
        return templateContent.replace(placeholder, replacement);
    }




    



}