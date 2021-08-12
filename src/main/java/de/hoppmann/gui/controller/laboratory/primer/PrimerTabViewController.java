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
import de.hoppmann.databases.dataDB.laboratory.PrimerAnnotation;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.stage.Stage;

public class PrimerTabViewController implements Initializable {

	@FXML TreeTableView<PrimerAnnotation> treeTableView;
	@FXML TreeTableColumn<PrimerAnnotation, String> primerNameCol;
	@FXML TreeTableColumn<PrimerAnnotation, String> sequenceCol;
	@FXML TreeTableColumn<PrimerAnnotation, String> lotNumberCol;
	@FXML TreeTableColumn<PrimerAnnotation, LocalDate> entryDateCol;
	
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
			
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	
		
	}
	
	
	


	private void prepareData(String geneName) {
		
		List<String> geneNames = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
		Collections.sort(geneNames);
		geneCBox.getItems().clear();
		geneCBox.getItems().addAll(geneNames);
		geneCBox.setEditable(true);
		geneCBox.getSelectionModel().select(oldChoice);
		TextFields.bindAutoCompletion(geneCBox.getEditor(), geneNames);
		
		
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
	
	
	
	
	
	
	
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		
		List<String> geneNames = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
		Collections.sort(geneNames);
		geneCBox.getItems().addAll(geneNames);
		geneCBox.setEditable(true);
		TextFields.bindAutoCompletion(geneCBox.getEditor(), geneNames);
		
		primerNameCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("primerName"));
		sequenceCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("sequence"));
		lotNumberCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, String>("lotNumber"));
		entryDateCol.setCellValueFactory(new TreeItemPropertyValueFactory<PrimerAnnotation, LocalDate>("entryDate"));
		
		geneCBox.focusedProperty().addListener(new ChangeListener<Boolean>() {
			@Override
			public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
				if (oldValue) {
					List<String> geneNameList = DbConnectionHolder.getInstance().getPrimerDB().getGeneNameList();
					if (geneNameList.contains(geneCBox.getValue()))
						System.out.println(DbConnectionHolder.getInstance().getPrimerDB().getPrimerAnnotationByGeneName(geneCBox.getValue()).size());
						prepareData(geneCBox.getValue());
				}
			}
		});
		
	}
}
