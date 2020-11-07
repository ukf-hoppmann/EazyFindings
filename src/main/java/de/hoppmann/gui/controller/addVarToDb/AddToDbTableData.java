package de.hoppmann.gui.controller.addVarToDb;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class AddToDbTableData {

	
	
	private Boolean addToDb = false;
	
	private String patIdInTable;
	private String patIdInDb;
	private PatientInfo patInfo;
	private RunInfo runInfo;
	private Map<PatientInfo, List<RunInfo>> patInfoRunInfoMap;
	private Map<String, PatientInfo> patIdPatInfoMap;
	
	
	public Map<String, RunInfo> getRunNumberRunInfoMap () {

		Map<String, RunInfo> runNumberRunInfoMap = new HashMap<String, RunInfo>();
		if (patIdPatInfoMap.containsKey(patIdInTable)) {
			List<RunInfo> runList = DbConnectionHolder.getInstance().getSeqManagerDB().getRunInfoList(patIdPatInfoMap.get(patIdInTable));
			for (RunInfo curRun : runList) {
				runNumberRunInfoMap.put(curRun.getRunNumber(), curRun);
			}
		}
			
		return runNumberRunInfoMap;
	}
	
	
	public List<String> getRunNumberList () {
		List<String> runNumberList = new LinkedList<String>(getRunNumberRunInfoMap().keySet());
		Collections.sort(runNumberList);
		return runNumberList;
	}
	
	
	
	public List<String> getFullPatIdList () {
		List<String> fullPatList = new LinkedList<String>(patIdPatInfoMap.keySet());
		Collections.sort(fullPatList);
		return fullPatList;
	}
	
	
	
	
	
	
	
	public Boolean getAddToDb() {
		return addToDb;
	}
	public void setAddToDb(Boolean addToDb) {
		this.addToDb = addToDb;
	}
	public String getPatIdInTable() {
		return patIdInTable;
	}
	public void setPatIdInTable(String patIdInTable) {
		this.patIdInTable = patIdInTable;
	}
	public String getPatIdInDb() {
		return patIdInDb;
	}
	public void setPatIdInDb(String patIdInDb) {
		this.patIdInDb = patIdInDb;
	}
	public PatientInfo getPatInfo() {
		return patInfo;
	}
	public void setPatInfo(PatientInfo patInfo) {
		this.patInfo = patInfo;
	}
	public RunInfo getRunInfo() {
		return runInfo;
	}
	public void setRunInfo(RunInfo runInfo) {
		this.runInfo = runInfo;
	}
	public Map<PatientInfo, List<RunInfo>> getPatInfoRunInfoMap() {
		return patInfoRunInfoMap;
	}
	public void setPatInfoRunInfoMap(Map<PatientInfo, List<RunInfo>> patInfoRunInfoMap) {
		this.patInfoRunInfoMap = patInfoRunInfoMap;
	}
	public Map<String, PatientInfo> getPatIdPatInfoMap() {
		return patIdPatInfoMap;
	}
	public void setPatIdPatInfoMap(Map<String, PatientInfo> patIdPatInfoMap) {
		this.patIdPatInfoMap = patIdPatInfoMap;
	}
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
//	private TableView tableView;
//	
//	private TextField patIdInInputField;
//	private ComboBox<String> patIdinDbCBox = new ComboBox<String>();
//	private ComboBox<String> runNumberCBox = new ComboBox<String>();
//	private CheckBox confirmAddBox = new CheckBox();
//
//	private Map<String, List<String>> patIdToRunNumberMap;
//	private String patId;
//	
//	
//	
//	public PrepareAddToDbTable(Map<String, List<String>> patIdToRunNumberMap, String patId) {
//		this.patIdToRunNumberMap = patIdToRunNumberMap;
//		this.patId = patId;
//	}
//	
//	
//	
//	protected void newPatIdInInput () {
//		patIdInInputField = new TextField(patId);
//		patIdInInputField.setEditable(false);
//		patIdInInputField.prefWidthProperty().bind(tableView.widthProperty().divide(4));
//	}
//
//	
//	
//	
//	protected void preparePatIdInDb (List<String> allPatIds) {
//		patIdinDbCBox.getItems().addAll(allPatIds);
//		if (allPatIds.contains(patId)) {
//			patIdinDbCBox.getSelectionModel().select(patId);
//		}
//		patIdinDbCBox.setEditable(false);
//		patIdinDbCBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
//
//		patIdinDbCBox.valueProperty().addListener(new ChangeListener<String>() {
//			@Override
//			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
//				if (newValue != null && newValue  != "") {
//					patId = newValue;
//					prepareRunNumberCBox(newValue);
//					checkConfirmAddBox();
//				}
//			}
//		});
//	}
//	
//	
//	
//	protected void checkConfirmAddBox () {
//		
//		if (patIdinDbCBox.getValue() != null && runNumberCBox.getValue() != null) {
//			confirmAddBox.setSelected(true);
//		} else {
//			confirmAddBox.setSelected(false);
//		}
//		
//	}
//	
//	
//	
//	
//	
//	protected void prepareRunNumberCBox (String patId) {
//		
//		runNumberCBox.getItems().clear();
//		List<String> runList = patIdToRunNumberMap.get(patId);
//		if (runList != null && runList.size() > 0) {
//			Collections.sort(runList);
//			runNumberCBox.getItems().addAll(runList);
//			runNumberCBox.getSelectionModel().selectLast();
//		}
//		runNumberCBox.setEditable(false);
//		runNumberCBox.prefWidthProperty().bind(tableView.widthProperty().divide(4));
//	}
//	
//	
//	
//	public TextField getPatIdInInputField() {
//		return patIdInInputField;
//	}
//
//	public void setPatIdInInputField(TextField patIdInInputField) {
//		this.patIdInInputField = patIdInInputField;
//	}
//
//	public ComboBox<String> getPatIdinDbCBox() {
//		return patIdinDbCBox;
//	}
//
//	public void setPatIdinDbCBox(ComboBox<String> patIdinDbCBox) {
//		this.patIdinDbCBox = patIdinDbCBox;
//	}
//
//	public ComboBox<String> getRunNumberCBox() {
//		return runNumberCBox;
//	}
//
//	public void setRunNumberCBox(ComboBox<String> runNumberCBox) {
//		this.runNumberCBox = runNumberCBox;
//	}
//
//	public CheckBox getConfirmAddBox() {
//		return confirmAddBox;
//	}
//
//	public void setConfirmAddBox(CheckBox confirmAddBox) {
//		this.confirmAddBox = confirmAddBox;
//	}
	
	
	
	
}
