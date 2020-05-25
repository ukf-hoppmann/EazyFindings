/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.configDB.seqManager.FilterInfo;
import de.hoppmann.databases.configDB.seqManager.PatientInfo;
import de.hoppmann.databases.configDB.seqManager.RunInfo;
import de.hoppmann.databases.configDB.seqManager.SeqManagerDB;
import de.hoppmann.gui.controller.mainView.MainViewController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author hoppmann
 */
public class EazyFindings extends Application {
    
    
    
    
    
    
    
    
    
	private File redirectToLog() throws FileNotFoundException {

		String logDirName = "logs";

		File logDir = new File(logDirName);
		if (!logDir.exists()){
			logDir.mkdir();
		}



		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		Date date = new Date();
		String errorOut = logDir + File.separator + dateFormat.format(date) + "_ERROR";
		String standardOut = logDir + File.separator + dateFormat.format(date) + "_STD-OUT";

		PrintStream errorStream = new PrintStream(errorOut);
		System.setErr(errorStream);

		PrintStream standardStream = new PrintStream(standardOut);
		System.setOut(standardStream);


		return logDir;
	}

    
    
    
    
    
    
    
    @Override
    public void start(Stage stage) throws Exception {
	
    	
//    	SeqManagerDB seqDb = DbConnectionHolder.getSeqManagerDB();
////    	
////    	PatientInfo patInfo = new PatientInfo();
////    	patInfo.getPatientID().setFamilyId("1");
////    	patInfo.getPatientID().setPatientId("2");
////    	
////    	RunInfo runInfo = new RunInfo();
////    	runInfo.setRunNumber(2);
////    	runInfo.setPatientInfo(patInfo);
////    	
////    	FilterInfo filterInfo = new FilterInfo();
////    	filterInfo.setRunInfo(runInfo);
////    	
//////    	seqDb.persist(patInfo);
//////    	seqDb.persist(patInfo, runInfo);
////    	seqDb.persist(patInfo, runInfo, filterInfo);
//    	
//    	Platform.exit();
    	
    	
    	
    	
    	
    	
//    	redirectToLog();
    	
    	
    	String databaseDir = "databases";
    	File file = new File(databaseDir);
    	if (!file.exists()) {
    		file.mkdir();
    	}
    	
    	
    	FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/MainView.fxml")); 
        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root);
        stage.setTitle("EazyFindings");
        stage.setScene(scene);
        
        MainViewController mainViewController = fxmlLoader.getController();
        mainViewController.perpareUserNameCBox(null);
        stage.show();
	
        
    }

    
    
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    	launch(args);
    }

}
