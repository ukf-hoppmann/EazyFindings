package de.hoppmann.gui.controller.laboratory.primer;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;

import org.controlsfx.control.textfield.TextFields;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerAnnotation;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerDB;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableCell;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class PrimerTabViewController implements Initializable {

	@FXML TreeTableView<PrimerAnnotation> treeTableView;
	@FXML TreeTableColumn<PrimerAnnotation, String> primerNameCol;
	@FXML TreeTableColumn<PrimerAnnotation, String> sequenceCol;
	@FXML TreeTableColumn<PrimerAnnotation, String> lotNumberCol;
	@FXML TreeTableColumn<PrimerAnnotation, LocalDate> entryDateCol;
	@FXML TreeTableColumn<PrimerAnnotation, String> notesColumn;
	@FXML TreeTableColumn<PrimerAnnotation, Integer> aliquoteCol;
	
	@FXML ComboBox<String> geneCBox;
	
	
	
	
	@FXML
	private void newPrimerButton (ActionEvent event) {
		try {
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/laboratory/primer/PrimerEntryMask.fxml"));
		Parent root = fxmlLoader.load();
		
		Stage stage = new Stage();
		stage.setTitle("Enter new Primer");
		stage.setScene(new Scene(root));
		
		PrimerEntryMaskController primerEntryMaskController = fxmlLoader.getController();
		primerEntryMaskController.init();
		
		stage.showAndWait();
		prepareGeneBox();
		treeTableView.refresh();
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	@FXML
	private void editPrimerButton(ActionEvent event) {
		
		if (treeTableView.getSelectionModel().getSelectedItem() == null)
			return;
		
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/laboratory/primer/PrimerEntryMask.fxml"));
			Parent root = fxmlLoader.load();
			
			Stage stage = new Stage();
			stage.setTitle("Enter new Primer");
			stage.setScene(new Scene(root));
			
			PrimerEntryMaskController primerEntryMaskController = fxmlLoader.getController();
			primerEntryMaskController.init(geneCBox.getValue(), treeTableView.getSelectionModel().getSelectedItem().getValue());
			
			stage.showAndWait();
			prepareGeneBox();
			treeTableView.refresh();
			
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

	
	
	private void prepareGeneBox () {
		List<String> geneNames = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
		Collections.sort(geneNames);
		geneCBox.getItems().clear();
		geneCBox.getItems().addAll(geneNames);
		geneCBox.setEditable(true);
		TextFields.bindAutoCompletion(geneCBox.getEditor(), geneNames);
	}
	


	private void prepareData(String geneName) {
		
		List<PrimerAnnotation> primerAnnotationList = DbConnectionHolder.getInstance().getPrimerDB().getPrimerAnnotationByGeneName(geneName);
		Multimap<String, PrimerAnnotation> primerNameAnnoMap = HashMultimap.create();
		primerAnnotationList.stream().forEach(data -> primerNameAnnoMap.put(data.getPrimerName(), data));
		List<String> primerNameList = new LinkedList<>(primerNameAnnoMap.keySet());
		Collections.sort(primerNameList);
		
		TreeItem<PrimerAnnotation> hiddenRoot = new TreeItem<PrimerAnnotation>(new PrimerAnnotation());
		for (String curPrimerName : primerNameList) {
			TreeItem<PrimerAnnotation> root = new TreeItem<>(new PrimerAnnotation(curPrimerName));
			for (PrimerAnnotation curAnno : primerNameAnnoMap.get(curPrimerName)) {
				TreeItem<PrimerAnnotation> child = new TreeItem<PrimerAnnotation>(curAnno);
				root.getChildren().add(child);
			}
			hiddenRoot.getChildren().add(root);
 		}
		treeTableView.setRoot(hiddenRoot);
		treeTableView.setShowRoot(false);
	}
	
	
	
	private void checkExpiredPrimers (Boolean autoCheck) {
		ConfigDB configDB = DbConnectionHolder.getInstance().getConfigDB();
		if (!configDB.getUser().getLastCheckedPrimer().isBefore(LocalDate.now().minusDays(1)) && autoCheck)
			return;
		PrimerDB primDB = DbConnectionHolder.getInstance().getPrimerDB();
		List<PrimerAnnotation> primAnnoList = primDB.getExpiredPrimer();
		configDB.getUser().setLastCheckedPrimer(LocalDate.now());
		configDB.persist();
		
		
		if (primAnnoList.size() > 0) {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/laboratory/primer/ExpiredPrimerWarningView.fxml"));
			try {
				Parent root = fxmlLoader.load();
				Stage stage = new Stage();
				stage.setTitle("Expired primers");
				stage.setScene(new Scene(root));
				
				ExpiredPrimersWarningViewController expiredPrimersViewController = fxmlLoader.getController();
				expiredPrimersViewController.init(primAnnoList);
				stage.showAndWait();
				
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
	}
	
	
	private Node createAlequoteField(PrimerAnnotation primAnno) {
		
		if (primAnno != null && primAnno.getNumberOfAliquotes() != null && primAnno.getNumberOfAliquotes() != -1) {
			TextField aliquoteFiled = new TextField();
			aliquoteFiled.setText(primAnno.getNumberOfAliquotes().toString());
			aliquoteFiled.setPrefSize(50, 25);
			aliquoteFiled.setEditable(false);

			Button removeButton = new Button("-");
			removeButton.setPrefHeight(25);
			removeButton.setPrefWidth(25);
			removeButton.setOnAction(action -> {
				primAnno.setNumberOfAliquotes(primAnno.getNumberOfAliquotes() - 1);
				DbConnectionHolder.getInstance().getPrimerDB().persist(primAnno);
				treeTableView.refresh();
			});
			
			Button addButton = new Button("+");
			addButton.setPrefHeight(25);
			addButton.setPrefWidth(25);
			addButton.setOnAction(action -> {
				primAnno.setNumberOfAliquotes(primAnno.getNumberOfAliquotes() + 1);
				DbConnectionHolder.getInstance().getPrimerDB().persist(primAnno);
				treeTableView.refresh();
			});
			
			
			GridPane pane = new GridPane();
			pane.setHgap(5);
			pane.add(aliquoteFiled, 0, 0);
			pane.add(removeButton, 1, 0);
			pane.add(addButton, 2, 0);
			return pane;
		} else
			return null;
	}
	
	
	
	public void init (boolean autoCheck) {
		checkExpiredPrimers(autoCheck);
	}
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		prepareGeneBox();
		
		primerNameCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("primerName"));
		sequenceCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("sequence"));
		lotNumberCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("lotNumber"));
		entryDateCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, LocalDate>("entryDate"));
		notesColumn.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("notes"));
		
		geneCBox.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					List<String> geneNameList = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
					if (geneNameList.contains(geneCBox.getValue()))
						prepareData(geneCBox.getValue());
				}
			}
		});
		
		aliquoteCol.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getValue().getNumberOfAliquotes()).asObject());
		aliquoteCol.setCellFactory(col -> {
			TreeTableCell<PrimerAnnotation, Integer> cell = new TreeTableCell<>();
			cell.itemProperty().addListener((observableValue, oldValue, newValue) -> {
				Node grid = createAlequoteField(cell.getTreeTableRow().getItem());
				cell.graphicProperty().bind(Bindings.when(cell.emptyProperty()).then((Node) null).otherwise(grid));
			});
			return cell;
		});
		
		
	}
}
