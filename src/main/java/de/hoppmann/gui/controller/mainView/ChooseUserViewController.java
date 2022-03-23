package de.hoppmann.gui.controller.mainView;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.MariaDbConfigurations;
import de.hoppmann.databases.dataDB.config.User;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

/**
 * 
 * @author hoppmann
 * This class handles the view for choosing the working database and the user to be used.
 *
 */

public class ChooseUserViewController implements Initializable{
	

	@FXML private ComboBox<String> dbCBox;
	@FXML private ComboBox<String> userCBox;
	private String chosenDB;
	
	private List<String> dbNameList = Arrays.asList("Diagnostic", "Scientific");
	
	
	@FXML 
	private void okButtonAction () {
		
		
		
		Stage stage = (Stage) dbCBox.getScene().getWindow();
		stage.close();
	}
	
	
	
	@FXML 
	private void newUserButton () {
		TextInputDialog dialog = new TextInputDialog();
//		dialog.setTitle("New User");
		dialog.setHeaderText("New user name");
		dialog.setContentText("Name:");
		Optional<String> result = dialog.showAndWait();
		
		result.ifPresent(name -> {
			DbConnectionHolder.getInstance().getConfigDB().setUser(new User(name));
			DbConnectionHolder.getInstance().getConfigDB().persist();
			userCBox.setValue(name);
		});
		
	}
	
	
	private void fillDatabaseBox () {
		dbCBox.getItems().addAll(dbNameList);
		dbCBox.getSelectionModel().select("Diagnostic");
	}
	
	
	
	private void fillUserBox (String dbName) {
		if (dbName == "Diagnostic") {
			MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigDBMariaDbDiagnostic.cfg.xml");
//			MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigSqlServerDiagnostic.cfg.xml");

		} else if (dbName == "Scientific") {
			MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigDBMariaDbScientific.cfg.xml");
//			MariaDbConfigurations.prepareConfigurations("hibernate/hibernateConfigSqlServerDiagnostic.cfg.xml");
		}
		List<String> userList = DbConnectionHolder.getInstance().getConfigDB().getNameList();
		userCBox.getItems().clear();
		userCBox.getItems().addAll(userList);
		if (userList.contains("Anselm"))
			userCBox.getSelectionModel().select("Anselm");
		
	}
	
	
	
	public void init() {
		fillDatabaseBox();
	}
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		
		dbCBox.valueProperty().addListener((optins, oldValue, newValue) -> {
			fillUserBox(newValue);
			chosenDB = newValue;
		});
		
		userCBox.valueProperty().addListener((options, oldValue, newValue) -> {
			if (newValue != null)
				DbConnectionHolder.getInstance().getConfigDB().loadUserByName(newValue);
		});
	}



	public String getChosenDB() {
		return chosenDB;
	}
	
	

}
