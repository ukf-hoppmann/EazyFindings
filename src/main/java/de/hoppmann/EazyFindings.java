/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.mainView.ChooseUserViewController;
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





	private void redirectToLog() throws FileNotFoundException {

		String logDirName = "logs";

		File logDir = new File(logDirName);
		if (!logDir.exists()){
			logDir.mkdir();
		}



		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		Date date = new Date();
		String errorOut = logDir + File.separator + dateFormat.format(date) + "_ERROR.txt";

		PrintStream errorStream = new PrintStream(errorOut);
		System.setErr(errorStream);

//		return logDir;
	}




	
	private void preparation(Stage stage) {
		String databaseDir = "databases";
		File file = new File(databaseDir);
		if (!file.exists()) {
			file.mkdir();
		}


		stage.setOnCloseRequest(event -> {
			DbConnectionHolder.getInstance().closeSession();
			Platform.exit();
		});
	}
	

	
	
	private ChooseUserViewController chooseUser() throws IOException {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/mainView/ChooseUserView.fxml"));
		Parent root = loader.load();
		Stage choiceStage = new Stage ();
		choiceStage.setTitle("Choose database and user");
		choiceStage.setScene(new Scene(root));
		
		ChooseUserViewController chooseUserViewController = loader.getController();
		chooseUserViewController.init();
		choiceStage.showAndWait();
		return chooseUserViewController;
	}
	
	
	
	
	private void startMainView(String chosenDbName) throws IOException {
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/mainView/MainView.fxml")); 
		Parent root = fxmlLoader.load();
		Scene scene = new Scene(root);
		Stage stage = new Stage();
		stage.setTitle("EazyFindings - " + chosenDbName);
		stage.setScene(scene);

		stage.show();
	}
	
	
	
	
	
	

	@Override
	public void start(Stage stage) throws Exception {
		
		// preparation(stage);

		// ChooseUserViewController chosenDb = chooseUser();

		// startMainView(chosenDb.getChosenDB());
		
		
		
		
		
		
		preparation(stage);
		
		if (!getParameters().getRaw().contains("testing")) {
			redirectToLog();
		}
		
		ChooseUserViewController chosenDb = chooseUser();
		startMainView(chosenDb.getChosenDB());

	}







	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		launch(args);
	}

}
