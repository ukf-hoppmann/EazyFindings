package de.hoppmann.databases.configDB.seqManager;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.OneToMany;

@Entity
public class PatientInfo {

	@EmbeddedId	
	private PatientID patientID;
	private String firstName;
	private String lastName;
	private Integer sequencing;
	private Integer filter;
	private Integer checks;
	private Integer reported;
	private Integer solved;
	private Integer urgent;
	private String notes;
	
	
	@OneToMany(mappedBy = "patientInfo", cascade = CascadeType.ALL)
	private List<RunInfo> runInfos = new ArrayList<RunInfo>();
	
	
	public PatientID getPatientID() {
		if (patientID == null) {
			patientID = new PatientID();
		}
		return patientID;
	}

	public void setPatientID(PatientID patientID) {
		this.patientID = patientID;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Integer getSequencing() {
		return sequencing;
	}

	public void setSequencing(Integer sequencing) {
		this.sequencing = sequencing;
	}

	public Integer getFilter() {
		return filter;
	}

	public void setFilter(Integer filter) {
		this.filter = filter;
	}

	public Integer getChecks() {
		return checks;
	}

	public void setChecks(Integer checks) {
		this.checks = checks;
	}

	public Integer getReported() {
		return reported;
	}

	public void setReported(Integer reported) {
		this.reported = reported;
	}

	public Integer getSolved() {
		return solved;
	}

	public void setSolved(Integer solved) {
		this.solved = solved;
	}

	public Integer getUrgent() {
		return urgent;
	}

	public void setUrgent(Integer urgent) {
		this.urgent = urgent;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	public List<RunInfo> getRunInfos() {
		return runInfos;
	}

	public void setRunInfos(List<RunInfo> runInfos) {
		this.runInfos = runInfos;
	}

	
	
	
	
	
	
	
	
	
	
	@Embeddable
	public class PatientID implements Serializable{
		private String familyId;
		private String patientId;
		public String getFamilyId() {
			return familyId;
		}
		public void setFamilyId(String familyId) {
			this.familyId = familyId;
		}
		public String getPatientId() {
			return patientId;
		}
		public void setPatientId(String patientId) {
			this.patientId = patientId;
		}
		
	}


























	
}
