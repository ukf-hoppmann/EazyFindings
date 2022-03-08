/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package de.hoppmann.gui.controller.mainView;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.common.collect.Lists;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.gui.controller.browseView.BrowseMainViewController;
import de.hoppmann.gui.controller.filterView.FilterMainViewController;
import de.hoppmann.gui.modelsAndData.FilterSettings;
import de.hoppmann.gui.modelsAndData.InputRepository;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author hoppmann
 * 
 * Table view of the variant data
 * 
 * filter button -> open view of for filtering variants
 * 
 * browse button -> open view for browsing actions
 * 					Own MAF, Internet, Internal databases
 * 
 */
public class DataTableTabViewController implements Initializable {

	@FXML private AnchorPane inputTableView;
	@FXML private Label varNumberLabel;
	private FilterMainViewController filterMainViewController;
	private MainViewController mainViewController;


	@FXML private InputTableViewController inputTableViewController;
	private TableView<InputRepositoryData> inputTable;
	private Stage filterStage;



//	int getDockSide(MouseEvent mouseEvent) {
//	    double minX = Double.POSITIVE_INFINITY;
//	    double minY = Double.POSITIVE_INFINITY;
//	    double maxX = 0;
//	    double maxY = 0;
//	    // Get "big" screen bounds
//	    ObservableList<Screen> screens = Screen.getScreens();
//	    for (Screen screen : screens) {
//	        Rectangle2D visualBounds = screen.getVisualBounds();
//	        minX = Math.min(minX, visualBounds.getMinX());
//	        minY = Math.min(minY, visualBounds.getMinY());
//	        maxX = Math.max(maxX, visualBounds.getMaxX());
//	        maxY = Math.max(maxY, visualBounds.getMaxY());
//	    }
//	    // Dock Left
//	    if (mouseEvent.getScreenX() == minX) {
//	        return 1;
//	    } else if (mouseEvent.getScreenX() >= maxX - 1) { // MaxX returns the width? Not width -1 ?!
//	        return 2;
//	    } else if (mouseEvent.getScreenY() <= minY) {   // Mac menu bar
//	        return 3;
//	    }
//	    return 0;
//	}





	@FXML
	private void filterButtonAction (ActionEvent event) {
		
//		System.out.println(Screen.getScreens());
//		System.out.println(Screen.getScreensForRectangle()));

		
		
		if (filterStage == null) {
			try {
				FXMLLoader fXMLLoader = new FXMLLoader(getClass().getResource("/fxml/filterView/FilterMainView.fxml"));

				Parent root = fXMLLoader.load();
				filterStage = new Stage();
				filterStage.setOnHiding(we -> filterStage = null);
				filterStage.setTitle("Choose filter settings");
				filterStage.setScene(new Scene(root));
				filterStage.setResizable(false);

				filterMainViewController = fXMLLoader.getController();
				filterMainViewController.init(this);

				filterStage.show();
			} catch (IOException ex) {
				Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
			}
		} else {
			filterStage.toFront();
		}
	}



	protected void reInitFilterMainView() {
		if (filterMainViewController != null) {
			filterMainViewController.init(this);
		}
	}









	@FXML
	protected void browseButtonAction (ActionEvent event) {
		try {

			// get current selected line and the gene Names
			InputRepositoryData selectedRow = inputTable.getSelectionModel().getSelectedItem();
			InputRepository inputRepo = InputRepository.getInstance();

			if (selectedRow == null || selectedRow.getAnnotation().getGeneName() == null ) {
				return;
			}

			// load browser view
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/browseView/BrowseMainView.fxml"));

			Parent root = fxmlLoader.load();
			Stage stage = new Stage();
			stage.setTitle("Browse gene information");
			stage.setScene(new Scene(root));

			BrowseMainViewController browseMainViewController = fxmlLoader.getController();
			browseMainViewController.init(inputRepo, selectedRow);

			stage.showAndWait();

			inputTable.refresh();

		} catch (IOException ex) {
			Logger.getLogger(DataTableTabViewController.class.getName()).log(Level.SEVERE, null, ex);
		}
	}










	public void refreshTable () {
		inputTableViewController.addGtColumns();
		List<String> columnSortOrder = DbConnectionHolder.getInstance().getConfigDB().getUser().getVisibleColumns();
		int numberOfVariants = inputTableViewController.fillInputTable(columnSortOrder);

		varNumberLabel.setText(numberOfVariants + " Variants");


		if (FilterSettings.getInstance().getIndexIdCol() != null) {
			List<String> patIdList = Lists.newArrayList(InputRepository.getInstance().getPatIds());
			String index = FilterSettings.getInstance().getIndexIdCol();
			patIdList.remove(index);
			String lableString = "Index: " + index;
			if (patIdList.size() > 0)
				lableString += " - Others: " + String.join("; ", patIdList); 
			mainViewController.getOpenedFileLable().setText(lableString);

		} else if (FilterSettings.getInstance().getIndexIdCol() == null && InputRepository.getInstance().getPatIds() != null) {
			mainViewController.getOpenedFileLable().setText(String.join("; ", InputRepository.getInstance().getPatIds()));
		} else {
			mainViewController.getOpenedFileLable().setText("");
		}	
	}








	public void init(MainViewController mainViewController) {
		this.mainViewController = mainViewController;
	}






	/**
	 * Initializes the controller class.
	 */
	@Override
	public void initialize(URL url, ResourceBundle rb) {


		inputTable = inputTableViewController.getInputTableView();

		inputTable.setOnMouseClicked(new EventHandler<MouseEvent>() {
			@Override
			public void handle(MouseEvent event) {
				if (event.getButton().equals(MouseButton.PRIMARY)) {
					if (event.getClickCount() == 2) {
						browseButtonAction(new ActionEvent());
					}
				}
			}
		});



	}    









	public TableView<InputRepositoryData> getInputTableView() {
		return inputTable;
	}

	public void setInputTableView(TableView<InputRepositoryData> inputTableView) {
		this.inputTable = inputTableView;
	}




	/**
	 * @return the varNumberLabel
	 */
	public Label getVarNumberLabel() {
		return varNumberLabel;
	}





	/**
	 * @param varNumberLabel the varNumberLabel to set
	 */
	public void setVarNumberLabel(Label varNumberLabel) {
		this.varNumberLabel = varNumberLabel;
	}


	public InputTableViewController getInputTableViewController () {
		return inputTableViewController;
	}











}
