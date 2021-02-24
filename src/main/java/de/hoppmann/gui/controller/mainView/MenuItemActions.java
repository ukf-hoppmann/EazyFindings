package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.dataReadIn.CheckForEvidences;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import de.hoppmann.gui.controller.tableToDbConnection.AddToDbController;
import de.hoppmann.gui.controller.tableToDbConnection.LoadFromDbViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.handleOutput.FileOutWriter;
import de.hoppmann.handleOutput.SaveSampleSheet;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ChoiceDialog;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

public class MenuItemActions {


	private MainViewController mainViewController;



	public MenuItemActions(MainViewController mainViewController) {
		this.mainViewController = mainViewController;
	}



	
	
	protected void createSampleSheetItem() {
		
		List<String> runNumberList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList();
		
		ChoiceDialog<String> dialog = new ChoiceDialog<String>();
		dialog.getItems().addAll(runNumberList);
		dialog.setTitle("Create SampleSheet");
		dialog.setHeaderText(null);
		dialog.setContentText("Choose run: ");
		
		Optional<String> result = dialog.showAndWait();
		if (result.isPresent()) {
			new SaveSampleSheet(result.get());
		}
		
		
		
		
	}
	
	
	
	protected void fileClearInputItem() {
		InputRepository.getInstance().clear();
		mainViewController.dataTableTabViewController.refreshTable();
	}
	
	



	protected void settingsRemarksItem () {
		String text = "Automatic classification by:\n"
				+ "-> percentDamagin by min 3 totalPredictions\n"
				+ "-> ClinVar \"Patho\""
				+ "-> Pred45Dec by min 2 total Predictions\n"
				+ "-> Pred15Dec by min 2 total Predictions\n"
				+ "-> ACMG (When annotated externally)\n"
				+ "\n\n"
				+ "0 = HOM_REF\n"
				+ "2 = missing (mostly HOM_REF)\n"
				+ "1 = HET\n"
				+ "3 = HOM_ALT\n";


		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Information about classification");
		alert.setHeaderText(null);
		alert.setContentText(text);
		alert.showAndWait();
	}




	protected void fileOpenFromDbItem() {

		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/tableToDbConnection/OpenFromDbView.fxml"));

		try {
			Parent root = fxmlLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Load patients");
			stage.setScene(new Scene(root));

			LoadFromDbViewController openFromDbViewController = fxmlLoader.getController();
			openFromDbViewController.init();

			stage.showAndWait();
			if (openFromDbViewController.isOkButton()) {
				FilterSettings.getInstance().clear();
				mainViewController.dataTableTabViewController.refreshTable();
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



	}



	protected void fileExportItem() {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();

		FileChooser chooser = new FileChooser();
		if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
			chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
		}
		chooser.setTitle("Export to file");
		chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*.ez"));



		File fileOut = chooser.showSaveDialog(new Stage());
		if (fileOut != null) {
			if (!fileOut.getName().endsWith(".ez")) {
				fileOut = new File(fileOut.getAbsoluteFile().toString() + ".ez");
			}
		}


		try {
			new FileOutWriter().exportToFile(fileOut, true);
		} catch (Exception e) {
			Alert errorAlert = new Alert(AlertType.ERROR);
			errorAlert.setHeaderText(null);
			errorAlert.setContentText("An error occured while saving the file!");
			errorAlert.showAndWait();
		}
	}



	protected void fileAddToDbItem () {
		if (openFile()) {
			try {
				FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/tableToDbConnection/AddToDbView.fxml"));

				Parent root = fxmlLoader.load();
				Stage stage = new Stage();
				stage.setTitle("Add variants to database");
				stage.setScene(new Scene(root));

				AddToDbController addToDbController = fxmlLoader.getController();
				addToDbController.init();


				stage.showAndWait();

				if (addToDbController.isOkButtonPressed()) {
					InputRepository.getInstance().clear();
					mainViewController.dataTableTabViewController.refreshTable();
					mainViewController.storedFindingsTabViewController.refreshTable();
				}

			} catch (IOException ex) {
				Logger.getLogger(MainViewController.class.getName()).log(Level.SEVERE, null, ex);
			}
		}
	}



	protected void fileSaveItem() {

		if (InputRepository.getInstance().isFromDB()) {
			new AddOrRetrivePatientVariants().addVariants();
		} 
	}







	private boolean openFile () {

		boolean success = false;

		FileChooser chooser = new FileChooser();
		chooser.setTitle("Choose file to open");

		// open previous directory if available
		String lastUsedDir = DbConnectionHolder.getInstance().getConfigDB().getUser().getLastUsedFilePath(); 

		// choose last used directory
		if (lastUsedDir != null ) {
			if (new File(lastUsedDir).exists()) {
				chooser.setInitialDirectory(new File(lastUsedDir));
			}
		}


		File fileIn = chooser.showOpenDialog(new Stage());


		// save in configDB	
		if (fileIn != null) {

//			DbConnectionHolder.getInstance().getVariantsDB().closeSessions();

			// remember folder
			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastUsedFilePath(fileIn.getAbsoluteFile().getParent());
			DbConnectionHolder.getInstance().getConfigDB().persistFileInPath();

			new OpenFile(fileIn);

			success = true;
		}

		return success;

	}





	protected void fileOpenFromFileItem () {


		if (openFile()) {
			FilterSettings.getInstance().clear();
			new CheckForEvidences();
			mainViewController.dataTableTabViewController.refreshTable();
			mainViewController.dataTableTabViewController.reInitFilterMainView();

			//			mainViewController.openedFileLable.setText(fileIn.getName());

		}


		//		FileChooser chooser = new FileChooser();
		//		chooser.setTitle("Choose file to open");
		//
		//		// open previous directory if available
		//		String lastUsedDir = DbConnectionHolder.getInstance().getConfigDB().getUser().getLastUsedFilePath(); 
		//
		//		// choose last used directory
		//		if (lastUsedDir != null ) {
		//			if (new File(lastUsedDir).exists()) {
		//				chooser.setInitialDirectory(new File(lastUsedDir));
		//			}
		//		}
		//
		//
		//		File fileIn = chooser.showOpenDialog(new Stage());
		//
		//
		//		// save in configDB	
		//		if (fileIn != null) {
		//
		//			DbConnectionHolder.getInstance().getVariantsDB().closeSessions();
		//
		//			// remember folder
		//			DbConnectionHolder.getInstance().getConfigDB().getUser().setLastUsedFilePath(fileIn.getAbsoluteFile().getParent());
		//			DbConnectionHolder.getInstance().getConfigDB().persistFileInPath();
		//
		//			new OpenFile(fileIn);
		//			new CheckCatagories();
		//			mainViewController.dataTableTabViewController.refreshTable();
		//			mainViewController.dataTableTabViewController.reInitFilterMainView();
		//
		//			mainViewController.openedFileLable.setText(fileIn.getName());
		//
		//		}

	}







	protected void settingSettingsItem() {
		try {
			FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/settingsView/SettingMainView.fxml"));

			Parent root = fXMLLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Settings");
			stage.setScene(new Scene(root));

			SettingMainViewController settingMainViewController = fXMLLoader.getController();
			settingMainViewController.inject(mainViewController);
			settingMainViewController.init();



			stage.showAndWait();



			mainViewController.storedFindingsTabViewController.refreshTable();
			mainViewController.dataTableTabViewController.refreshTable();

		} catch (IOException ex) {
			Logger.getLogger(MainViewController.class.getName()).log(Level.SEVERE, null, ex);
		}
	}






	protected void fileCloseProgramItem() {
		Platform.exit();
	}




}
