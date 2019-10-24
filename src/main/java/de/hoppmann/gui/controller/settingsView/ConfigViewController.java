/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import de.hoppmann.databases.configDB.config.ConfigDB;
import de.hoppmann.databases.configDB.config.User;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class ConfigViewController implements Initializable {

	@FXML private ComboBox<String> userNameCBox;
	@FXML private TextField zygotPrefixField;
	@FXML private ComboBox<String> delimiterCBox;

	// delimiter choices
	List<String> delimChoices = new LinkedList<String>(Arrays.asList("Tab", "Comma", "Space", "Semicolon", "Colon"));
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void newUserButtonAction (ActionEvent event) {
		
		ConfigDB.getInstance().setUser(new User());
		updateBoxes();
		userNameCBox.getSelectionModel().select(null);
		userNameCBox.requestFocus();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void removeUserButtonAction(ActionEvent event) {

		User user = ConfigDB.getInstance().getUser();
		ConfigDB.getInstance().removeUser(user.getId());
		ConfigDB.getInstance().setUser(null);

		updateNameList();

	}
	
	
	
	
	
	
	
	
	
	
	protected void storeSettings () {
		User user = ConfigDB.getInstance().getUser();
		
		if (user == null) {
			user = new User();
			ConfigDB.getInstance().setUser(user);
		}
		
		
		user.setZygocityPrefix(zygotPrefixField.getText());
		user.setInputFileDelimiter(delimiterCBox.getValue());
		user.setUserName(userNameCBox.getValue());
		
	}
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	private void updateBoxes() {
		User user = ConfigDB.getInstance().getUser();

		if (user != null) {
			zygotPrefixField.setText(user.getZygocityPrefix());

			delimiterCBox.getItems().clear();
			delimiterCBox.getItems().addAll(delimChoices);
			delimiterCBox.getSelectionModel().select(user.getInputFileDelimiter());

		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	protected void updateNameList() {

		// prepare combobox for choosing user
		List<String> nameList = ConfigDB.getInstance().getNameList();
		userNameCBox.setEditable(true);
		
		if (nameList.size() > 0) {
			userNameCBox.getItems().clear();
			userNameCBox.getItems().addAll(nameList);
			
			// choose current user if available
			String curUser = null;
			if (ConfigDB.getInstance().getUser() != null) {
				curUser = ConfigDB.getInstance().getUser().getUserName();
			}

			if (curUser != null) {
				userNameCBox.getSelectionModel().select(curUser);
				loadConfig(curUser);

			} else {
				userNameCBox.getSelectionModel().selectFirst();
				loadConfig(userNameCBox.getValue());
			}
		} else {
			clearFields();
		}
	}
	

	
	
	
	
	
	
	
	
	
	
	
	private void clearFields() {
		userNameCBox.getItems().clear();
		zygotPrefixField.setText("");
		delimiterCBox.getSelectionModel().select(null);;
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void loadConfig(String userName) {
		
		ConfigDB.getInstance().getData(userName);
		updateBoxes();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	public void init () {
		
		updateNameList();
    	
    	
		
	}
	
	
	
	
	
	
	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

//		zygotPrefix.setText("gt_types.");

		userNameCBox.valueProperty().addListener(new ChangeListener<String>() {
                    @Override
                    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                    	if (oldValue != null && newValue != null && !oldValue.equals(newValue)) {
                    		loadConfig(newValue);
                    	}
                    }
                });
		
		
		
		
		delimiterCBox.setEditable(true);
		
	}
	
	
	
	
	

}
