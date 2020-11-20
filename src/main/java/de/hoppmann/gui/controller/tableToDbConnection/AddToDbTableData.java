package de.hoppmann.gui.controller.tableToDbConnection;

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
	
	
	
	public List<String> getFullPatIdInDbList () {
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
	
}
