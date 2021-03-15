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

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.User;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;

/**
 * FXML Controller class
 *
 * @author hoppmann
 */
public class ConfigViewController implements Initializable {

	@FXML private ComboBox<String> userNameCBox;
	@FXML private ComboBox<String> delimiterCBox;
	@FXML private CheckBox adminCheckBox;
	
	private ColumnSelectionViewController columnSelectionViewController;
	private FilemakerColumnsViewController filemakerColumnsViewController;

	// delimiter choices
	private Map<String, String> delimChoices = new TreeMap<String, String>();
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void newUserButtonAction (ActionEvent event) {
		DbConnectionHolder.getInstance().getConfigDB().setUser(new User());
		updateBoxes();
		columnSelectionViewController.init();
		filemakerColumnsViewController.init();
		userNameCBox.getSelectionModel().select(null);
		userNameCBox.requestFocus();
	}
	
	
	
	
	
	
	
	
	
	
	
	@FXML
	private void removeUserButtonAction(ActionEvent event) {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		DbConnectionHolder.getInstance().getConfigDB().removeUser(user);
		user = null;
		userNameCBox.setValue(null);
		updateNameList();
		columnSelectionViewController.init();
		filemakerColumnsViewController.init();

	}
	
	
	
	
	
	
	
	
	
	
	protected void storeSettings () {
		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		user.setUserName(userNameCBox.getValue());
		// check delimiter choice
		if (delimChoices.containsKey(delimiterCBox.getValue())) {
			user.setInputFileDelimiter(delimChoices.get(delimiterCBox.getValue()));
		} else {
			user.setInputFileDelimiter(delimiterCBox.getValue());
		}
		user.setAdmin(adminCheckBox.isSelected());
		DbConnectionHolder.getInstance().getConfigDB().setUser(user);
	}
	
	
	

	
	
	
	
	
	
	
	
	private void updateBoxes() {

		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		if (user != null) {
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

		User user = DbConnectionHolder.getInstance().getConfigDB().getUser();
		// prepare combobox for choosing user
		List<String> nameList = DbConnectionHolder.getInstance().getConfigDB().getNameList();
		userNameCBox.setEditable(true);
		
		if (nameList.size() > 0) {
			userNameCBox.getItems().clear();
			userNameCBox.getItems().addAll(nameList);
			
			// choose current user if available
			String curUser = null;
			if (user != null) {
				curUser = user.getUserName();
			}

			if (curUser != null && nameList.contains(curUser)) {
				userNameCBox.getSelectionModel().select(curUser);
				adminCheckBox.setSelected(user.getAdmin());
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
		adminCheckBox.setSelected(false);
		delimiterCBox.getSelectionModel().select(null);;
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	private void loadConfig(String userName) {
		DbConnectionHolder.getInstance().getConfigDB().getData(userName);
		updateBoxes();
	}
	
	
	
	
	
	
	
	
	
	
	
	public void init (ColumnSelectionViewController columnSelectionViewController, FilemakerColumnsViewController filemakerColumnsViewController) {
		this.columnSelectionViewController = columnSelectionViewController;
		this.filemakerColumnsViewController = filemakerColumnsViewController;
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
                    		
                    		if (DbConnectionHolder.getInstance().getConfigDB().getNameList().contains(newValue)) {
                    			loadConfig(newValue);
                    			columnSelectionViewController.init();
                    			filemakerColumnsViewController.init();
                    		} else {
                    			DbConnectionHolder.getInstance().getConfigDB().getUser().setUserName(newValue);
                    		}

                    	}
                    }
                });
		
		
		
		
		delimiterCBox.setEditable(true);
	}





	

}
