package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.dataReadIn.CalculateOwnMaf;
import de.hoppmann.dataReadIn.CheckForEvidences;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.addRetrieveVariantDB.AddOrRetrivePatientVariants;
import de.hoppmann.databases.dataDB.config.User;
import de.hoppmann.gui.controller.laboratory.primer.PrimerTabViewController;
import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import de.hoppmann.gui.controller.tableToDbConnection.AddToDbController;
import de.hoppmann.gui.controller.tableToDbConnection.OpenFromDbMainViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.handleOutput.FileOutWriter;
import de.hoppmann.handleOutput.SaveSampleSheet;
import de.hoppmann.handleOutput.SampleSheet.PrepareDragonSampleSheet;
import de.hoppmann.handleOutput.SampleSheet.SaveSampleSheet;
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
		super();
		this.mainViewController = mainViewController;
	}



	
	protected void fileCreateSampleSheetItem() {
		
		List<String> runNumberList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList();
		runNumberList.sort(Comparator.comparingInt(MenuItemActions::extractNumber).reversed());
		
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


	private static int extractNumber(String s) {
		java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\d+").matcher(s);
		return m.find() ? Integer.parseInt(m.group()) : 0;
	}


	protected void fileCreateDragonSampleSheet() {

		String runNumber = null;
		String templatePath = null;

		List<String> runNumberList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunNumberList();
		runNumberList.sort(Comparator.comparingInt(MenuItemActions::extractNumber).reversed());



		// choose run to export to sample sheet
		ChoiceDialog<String> dialog = new ChoiceDialog<String>();
		dialog.getItems().addAll(runNumberList);
		dialog.setTitle("Create SampleSheet for Dragen");
		dialog.setHeaderText(null);
		dialog.setContentText("Choose run: ");
		
		Optional<String> result = dialog.showAndWait();
		if (result.isPresent()) {
			runNumber = result.get();
		} else {
			return;
		}

		// choose template file
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Choose template file");
		File templateFile = chooser.showOpenDialog(new Stage());
		if (templateFile != null) {
			templatePath = templateFile.getAbsolutePath();
		} else {
			return;
		}

		// choose save location and save file
		PrepareDragonSampleSheet prep = new PrepareDragonSampleSheet();
		String sampleSheet = prep.prepareSampleSheet(new File(templatePath), runNumber);

		// Save the sampleSheet to a file
		FileChooser saveChooser = new FileChooser();
		saveChooser.setInitialFileName("SampleSheet_" + runNumber + ".csv");
		File outFilePath = saveChooser.showSaveDialog(new Stage());

		if (outFilePath != null) {
			prep.saveSampleSheet(sampleSheet, outFilePath);
		}


	}
	
	
	
	protected void fileClearInputItem() {
		InputRepository.getInstance().clear();
		DbConnectionHolder.getInstance().clearSession();
		mainViewController.dataTableTabViewController.refreshTable();
	}
	
	

	


	protected void settingsRemarksItem () {
		String text = "Automatic classification by:\n"
				+ "-> ClinVar \"Patho\""
				+ "-> Pred45Dec by min 2 total Predictions\n"
				+ "-> Pred15Dec by min 2 total Predictions\n"
				+ "-> ACMG \"Patho\"\n"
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




	public void fileOpenFromDbItem() {

		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/tableToDbConnection/OpenFromDbMainView.fxml"));

		try {
			Parent root = fxmlLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Load patients");
			stage.setScene(new Scene(root));


			OpenFromDbMainViewController openFromDbMainViewController = fxmlLoader.getController();
			openFromDbMainViewController.init();
			stage.showAndWait();
			if (openFromDbMainViewController.isOkButtonPressed()) {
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
		
		String suffix = ".tsv";
		
		FileChooser chooser = new FileChooser();
		if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
			chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
		}
		chooser.setTitle("Export table to file");
		chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*" + suffix));
		
		File fileOut = chooser.showSaveDialog(new Stage());
		if (fileOut != null) {
			if (!fileOut.getName().endsWith(suffix)) 
				fileOut = new File(fileOut.getAbsoluteFile().toString() + suffix);
		}
		
		try {
			new FileOutWriter().exportToFile(fileOut, mainViewController.getDataTableTabViewController().getInputTableView());;
		} catch (Exception e) {

			e.printStackTrace();
			
			Alert errorAlert = new Alert(AlertType.ERROR);
			errorAlert.setHeaderText(null);
			errorAlert.setContentText("An error occured while saving the file!");
			errorAlert.showAndWait();
		}
		
		
//		Alert alert = new Alert(AlertType.ERROR);
//		alert.setHeaderText(null);
//		alert.setContentText("This option is currently functionless. Might be reintegrated in a later version.");
//		alert.show();
		
//		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
//
//		String suffix = ".csv";
//		
//		FileChooser chooser = new FileChooser();
//		if (user.getLastSavedFilePath() != null && new File(user.getLastSavedFilePath()).exists()) {
//			chooser.setInitialDirectory(new File(user.getLastSavedFilePath()));
//		}
//		chooser.setTitle("Export to file");
//		chooser.getExtensionFilters().add(new ExtensionFilter("Eazy Findings output format", "*" + suffix));
//
//
//
//		File fileOut = chooser.showSaveDialog(new Stage());
//		if (fileOut != null) {
//			if (!fileOut.getName().endsWith(suffix)) {
//				fileOut = new File(fileOut.getAbsoluteFile().toString() + suffix);
//			}
//		}
//
//
//		try {
//			new FileOutWriter().exportToFile(fileOut, false);
//		} catch (Exception e) {
//			Alert errorAlert = new Alert(AlertType.ERROR);
//			errorAlert.setHeaderText(null);
//			errorAlert.setContentText("An error occured while saving the file!");
//			errorAlert.showAndWait();
//		}
	}



	protected void fileAddToDbItem () {
		if (openFile()) {
			DbConnectionHolder.getInstance().clearSession();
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
					// new CalculateOwnMaf();
					mainViewController.dataTableTabViewController.refreshTable();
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

		}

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
			
			mainViewController.dataTableTabViewController.refreshTable();

		} catch (IOException ex) {
			Logger.getLogger(MainViewController.class.getName()).log(Level.SEVERE, null, ex);
		}
	}



	
	protected void fileCheckExpiredPrimerItem() {
		PrimerTabViewController primerTabViewController = new PrimerTabViewController();
		primerTabViewController.init(false);
	}
	
	



	protected void fileCloseProgramItem() {
		Platform.exit();
	}




}
