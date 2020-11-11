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
import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.gui.controller.mainView.MainViewController;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceDialog;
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

		PrintStream errorStream = new PrintStream(errorOut);
		System.setErr(errorStream);

		return logDir;
	}

    
    
    
    
    
    
    
    @Override
    public void start(Stage stage) throws Exception {
	
    	
    	
    	
    	
    	
    	
//    	PatientInfo patInfo = new PatientInfo();
//    	patInfo.setFid("555");
//    	patInfo.setIid("333");
////    	patInfo.setPatientId(new Long(1));
//    	
//    	DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo);
//    	RunInfo runInfo = new RunInfo();
//    	runInfo.setRunNumber("111");
////    	runInfo.setRunInfoId(new Long(1));
//    	
//    	DbConnectionHolder.getInstance().getSeqManagerDB().persist(patInfo, runInfo);
//    	
//    	
//    	Annotations anno = new Annotations();
//    	anno.setGeneName("HALLO");
//    	anno.getAnnotationId().setChr("1");
//    	anno.getAnnotationId().setStart(1);
//    	anno.getAnnotationId().setEnd(2);
//    	anno.getAnnotationId().setRef("A");
//    	anno.getAnnotationId().setAlt("B");
//
//    	
//    	Variants variant = new Variants();
//    	variant.setAnnotations(anno);
//    	variant.setPatientInfo(patInfo);
//    	variant.setRunInfo(runInfo);
////    	variant.setVarId(new Long(1));
//    	
//    	DbConnectionHolder.getInstance().getVariantsDB().persistVariant(variant);
//    	
//    	Platform.exit();
    	
    	
    	
//    	redirectToLog();
    	
    	ConfigDB config = DbConnectionHolder.getInstance().getConfigDB();
//    	ObservableList<String> choices = FXCollections.observableArrayList(config.getNameList());
//    	ChoiceDialog<String> dialog = new ChoiceDialog<String>();
//    	dialog.getItems().addAll(choices);
//    	dialog.setTitle("Choose User");
//    	dialog.setHeaderText(null);
//    	dialog.setContentText("BLUB");
//    	
//    	dialog.showAndWait();
//    	
//    	if (dialog.getSelectedItem() != null) {
//    		config.getData(dialog.getSelectedItem());
//    	}
    	
    	config.getData(config.getNameList().iterator().next());
    	
    	
    	
    	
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
        
        stage.show();
    
        
        
        
	
      
    }

    
    
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    	launch(args);
    }

}
