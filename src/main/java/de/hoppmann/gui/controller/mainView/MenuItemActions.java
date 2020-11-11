package de.hoppmann.gui.controller.mainView;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import de.hoppmann.dataReadIn.CheckCatagories;
import de.hoppmann.dataReadIn.OpenFile;
import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.settingsView.SettingMainViewController;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MenuItemActions {
	
	
	private MainViewController mainViewController;
	

	
	public MenuItemActions(MainViewController mainViewController) {
		this.mainViewController = mainViewController;
	}





	protected void helpRemarksItem () {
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
	
	
	
	
	
	protected void fileOpenFromFileItem () {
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
			
			new OpenFile(fileIn, false);
			new CheckCatagories();
			mainViewController.dataTableTabViewController.refreshTable();
			mainViewController.dataTableTabViewController.reInitFilterMainView();
			
			mainViewController.openedFileLable.setText(fileIn.getName());
			
		}

	}
	
	
	
	
	
	
	
	protected void helpSettingsItem() {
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
