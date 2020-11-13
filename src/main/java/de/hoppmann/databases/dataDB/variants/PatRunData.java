package de.hoppmann.databases.dataDB.variants;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public class PatRunData {

	private PatientInfo patInfo;
	private RunInfo runInfo;
	
	public PatRunData(PatientInfo patInfo, RunInfo runInfo) {
		super();
		this.patInfo = patInfo;
		this.runInfo = runInfo;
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
	
	
	
}
