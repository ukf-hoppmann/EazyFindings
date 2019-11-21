/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.settingsView;

import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.ResourceBundle;
import java.util.TreeMap;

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
	
	private ColumnSelectionViewController columnSelectionViewController;

	// delimiter choices
	private Map<String, String> delimChoices = new TreeMap<String, String>();
	private User user = ConfigDB.getInstance().getUser();
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void newUserButtonAction (ActionEvent event) {
		
		user = new User();
		updateBoxes();
		columnSelectionViewController.fillBoxes();
		userNameCBox.getSelectionModel().select(null);
		userNameCBox.requestFocus();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void removeUserButtonAction(ActionEvent event) {

		ConfigDB.getInstance().removeUser(user.getId());
		user = null;
		updateNameList();

	}
	
	
	
	
	
	
	
	
	
	
	protected void storeSettings () {

		if (user == null) {
			user = new User();
			ConfigDB.getInstance().setUser(user);
		}
		
		user.setZygocityPrefix(zygotPrefixField.getText());
		user.setUserName(userNameCBox.getValue());
		
		// check delimiter choice
		if (delimChoices.containsKey(delimiterCBox.getValue())) {
			user.setInputFileDelimiter(delimChoices.get(delimiterCBox.getValue()));
		} else {
			user.setInputFileDelimiter(delimiterCBox.getValue());
		}
		
		ConfigDB.getInstance().setUser(user);
	}
	
	
	

	
	
	
	
	
	
	
	
	private void updateBoxes() {

		if (user != null) {
			zygotPrefixField.setText(user.getZygocityPrefix());

			delimiterCBox.getItems().clear();
			delimiterCBox.getItems().addAll(delimChoices.keySet());

			if (user.getInputFileDelimiter() != null) {

				// check the values for corresponding keys and if available set as chosen
				for (Entry<String, String> entry : delimChoices.entrySet()) {
					if (entry.getValue().equals(user.getInputFileDelimiter())) {
						delimiterCBox.getSelectionModel().select(entry.getKey());
					}
				}
			} else {
				delimiterCBox.getSelectionModel().selectFirst();
			}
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
			if (user != null) {
				curUser = user.getUserName();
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
		user = ConfigDB.getInstance().getUser();
		updateBoxes();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	public void init (ColumnSelectionViewController columnSelectionViewController) {
		this.columnSelectionViewController = columnSelectionViewController;
		updateNameList();
		
	}
	
	
	
	
	
	
	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {

		
		// prepare map with default deliminators
		delimChoices.put("Tab", "\t");
		delimChoices.put("Comma", ",");
		delimChoices.put("Space", " ");
		delimChoices.put("Semicolon", ";");
		delimChoices.put("Colon", ":");
		
				
		
		userNameCBox.valueProperty().addListener(new ChangeListener<String>() {
                    @Override
                    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                    	if (oldValue != null && newValue != null && !oldValue.equals(newValue)) {
                    		
                    		if (ConfigDB.getInstance().getNameList().contains(newValue)) {
                    			loadConfig(newValue);
                    			columnSelectionViewController.fillBoxes();
                    		} else {
                    			user.setUserName(newValue);
                    		}

                    	}
                    }
                });
		
		
		
		
		delimiterCBox.setEditable(true);
	}





	

}
