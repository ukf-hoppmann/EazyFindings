


package de.hoppmann.handleOutput.SampleSheet;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.LinkedList;
import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class PrepareDragonSampleSheet {
    
  
    

    

    private class RunData {
        private String patId;
        private String index1;
        private String index2;

        public RunData(String patId, String index1, String index2) {
            this.patId = patId;
            this.index1 = index1;
            this.index2 = index2;
        }
    }


    // Function to prepare the sample sheet by reading the template, modifying it with actual data, and returning the final content
    public String prepareSampleSheet(File templateFile, String runNumber) {
        String sampleSheet = readTemplate(templateFile);
        sampleSheet = modifyTemplate(sampleSheet, runNumber);
        
        
        return sampleSheet;

    }



    public void saveSampleSheet(String sampleSheetContent, File outFilePath) {
        // Save the sampleSheet to a file
       // Save the sampleSheet to a file
        try {
            File outputFile =outFilePath;
            java.nio.file.Files.write(outputFile.toPath(), sampleSheetContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    // Function to read the template file and return its content as a string
    private String readTemplate(File fileIn)  {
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
    private String modifyTemplate (String templateContent, String runNumber) {
        

        String modifiedContent = templateContent;
        List<RunData> runDataList = getRunData(runNumber);

        // Replace RunName placeholder
        modifiedContent = replacePlaceholder(modifiedContent, "<RUN_NAME_PLACEHOLDER>", runNumber);

        // replace BCL converter data placeholder
        String bclConverterDataString = "";
        for (RunData curRunData : runDataList){
            bclConverterDataString += curRunData.patId + "," + curRunData.index1 + "," + curRunData.index2 + "\n";
        }
        modifiedContent = replacePlaceholder(modifiedContent, "<BCL_CONVERTER_DATA_PLACEHOLDER>", bclConverterDataString);


        // replace <CLOUD_DRAGEN_ENRICHMENT_DATA_PLACEHOLDER>
        String cloudDragenEnrichmentDataString = "";
        for (RunData curRunData : runDataList){
            cloudDragenEnrichmentDataString += curRunData.patId + "\n";
        }
        modifiedContent = replacePlaceholder(modifiedContent, "<CLOUD_DRAGEN_ENRICHMENT_DATA_PLACEHOLDER>", cloudDragenEnrichmentDataString);



        // reoace <CLOUD_DATA_PLACEHOLDER>
        String cloudDataString = "";
        for (RunData curRunData : runDataList){
            String row = curRunData.patId;
            row += ",<ADD_PROJECT_HERE>";
            row += "," + curRunData.patId + "_" + curRunData.index1 + "_" + curRunData.index2;
            row += ",,";
            cloudDataString += row + "\n";
        }
        modifiedContent = replacePlaceholder(modifiedContent, "<CLOUD_DATA_PLACEHOLDER>", cloudDataString);



        return modifiedContent;
    }





    // Function to retrieve BCL converter data from the database and format it as a string for insertion into the sample sheet
    private List<RunData> getRunData(String runNumber) {
        List<RunInfo> runInfoList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunsByRunNumber(runNumber);
        List<RunData> outInfo = new LinkedList<RunData>();

        for (RunInfo curRun : runInfoList) {
            RunData runData = new RunData(
                curRun.getPatientInfo().getFid() + "_" + curRun.getPatientInfo().getIid(),
                curRun.getBarcode1(),
                curRun.getBarcode2()
            );
            outInfo.add(runData);
        }

        return outInfo;
    }




    // Helper function to replace a placeholder in the template content with the actual data
    private String replacePlaceholder(String templateContent, String placeholder, String replacement) {
        if (!templateContent.contains(placeholder)) {
            throw new IllegalStateException("Placeholder not found: " + placeholder);
        }
        return templateContent.replace(placeholder, replacement);
    }




    



}