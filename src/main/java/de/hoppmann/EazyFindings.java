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
import java.util.Optional;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.prepareReport.PrepareReport;
import javafx.application.Application;
import javafx.application.Platform;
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


		
		
		

		ConfigDB config = DbConnectionHolder.getInstance().getConfigDB();
		config.getData(config.getNameList().get(0));
//		System.out.println(config.getUser().getUserName());

		new PrepareReport(new PatientInfo());
		Platform.exit();


//		String databaseDir = "databases";
//		File file = new File(databaseDir);
//		if (!file.exists()) {
//			file.mkdir();
//		}
//
//
//		stage.setOnCloseRequest(event -> {
//
//			DbConnectionHolder.getInstance().closeSession();
//			Platform.exit();
//		});
//
////		redirectToLog();
//
//		ConfigDB config = DbConnectionHolder.getInstance().getConfigDB();
//
//
//		ObservableList<String> choices = FXCollections.observableArrayList(config.getNameList());
//		ChoiceDialog<String> dialog = new ChoiceDialog<String>();
//		dialog.getItems().addAll(choices);
//		if (config.getNameList().iterator().hasNext())
//			dialog.setSelectedItem(config.getNameList().iterator().next());
//		dialog.setTitle("Choose User");
//		dialog.setHeaderText(null);
//		dialog.setContentText("Choose User:");
//
//		Optional<String> result = dialog.showAndWait();
//
//		if (result.isPresent()) {
//			config.getData(dialog.getSelectedItem());
//		}
//
//
//
//
//
//		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/MainView.fxml")); 
//		Parent root = fxmlLoader.load();
//
//		Scene scene = new Scene(root);
//		stage.setTitle("EazyFindings");
//		stage.setScene(scene);
//
//		stage.show();






	}







	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		launch(args);
	}

}
