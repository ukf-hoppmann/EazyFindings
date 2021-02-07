package de.hoppmann.gui.controller.browseView;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.gui.modelsAndData.InputRepositoryData;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class OwnPatientViewController implements Initializable {
	
	
	 @FXML private TableView<Variant> tableView;
	 @FXML private TableColumn<Variant, String> patIdCol;
	 @FXML private TableColumn<Variant, String> phenotypeCol;
	 
	 
	 
	 
	 public void init (InputRepositoryData curRow) {
		 VariantDB vardb = DbConnectionHolder.getInstance().getVariantsDB();
		 SeqManagerDB seqDb = DbConnectionHolder.getInstance().getSeqManagerDB();
		 
		 System.out.println(curRow.getAnnotation());
		 List<Variant> varList = vardb.getVariantByAnnotation(curRow.getAnnotation());
		 varList.stream().forEach(var -> System.out.println(var.getVariantId().getPatientInfo().getPhenotype()));
//		 for (Variant var : varList) {
//			 List<PatientInfo> patinfoList = vardb.getPatientByVariant(var.getVariantId());
//			 patinfoList.stream().forEach(patInfo -> System.out.println(patInfo.getPhenotype()));
//		 }
//		 varList.stream().forEach(var -> System.out.println(var.getPatId()));

		 
//		 for (String key : curRow.getPatIdVariantsMap().keySet()) {
//			 
//			 List<String> split = new LinkedList<String>(Arrays.asList(key.split("_")));
//			 
//			 String iid = split.remove(split.size() - 1);
//			 String fid = split.stream().collect(Collectors.joining("_"));
//			 
//			 PatientInfo patientInfo = seqDb.getPatInfoByPatId(fid, iid);
//			 System.out.println(patientInfo.getPhenotype());
//			 
//			 
//			 
//			 List<Variant> varList = vardb.getVariantByAnnotation(curRow.getPatIdVariantsMap().get(key).getVariantId().getAnnotation());
//			 for (Variant var : varList) {
//				 List<PatientInfo> patinfoList = vardb.getPatientByVariant(var.getVariantId());
//				 patinfoList.stream().forEach(patInfo -> System.out.println(patInfo.getPhenotype()));
//			 }
//			 varList.stream().forEach(var -> System.out.println(var.getPatId()));
//		 }
	 }

	 
	 
	 
	 
	 
	 
	 
	 protected static class tableData {
		 
		 
		 
		 
		 
		 
		 
	 }
	 
	 
	 
	 
	 
	 @Override
	public void initialize(URL location, ResourceBundle resources) {
		
	}
	 
	 
}
