package de.hoppmann.databases.dataDB.config;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.sun.istack.NotNull;

/*
 * 
 * @param
 * 
 * 
 * Class holding values from/for the config DB
 * 
 */


@Entity
@Table(name = "user")
public class User {

	
//	private int idCol;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long userId;
	
	@Column(name = "userName", unique = true)
	@NotNull
	@Lob
	private String userName;
	
	@Lob
	private String lastUsedFilePath;
	@Lob
	private String lastSavedFilePath;
	@Lob
	private String lastSavedReportPath;
	private String inputFileDelimiter = "\t";
	private String fileMakerExportListCol;
	@Lob
	private String visibleColumns;
	private Boolean admin = false;
	private Integer igvPort;
	private String igvPath;
	private String igvStarter;
	private String bamFileDirectory;
	private String igvRefFilePath;
	@Basic
	private LocalDate lastCheckedPrimer; 
	
	private String clinvarApiKey;
	
	
	public User() {
	}

	public User(String userName) {
		this.userName = userName;
	}
	
	
	private Boolean checkNull (Boolean bool) {
		if (bool == null) {
			return false;
		} else {
			return bool;
		}
	}
	
	
	
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getLastUsedFilePath() {
		return lastUsedFilePath;
	}
	public void setLastUsedFilePath(String lastUsedFile) {
		this.lastUsedFilePath = lastUsedFile;
	}
	public String getInputFileDelimiter() {
		return inputFileDelimiter;
	}
	public void setInputFileDelimiter(String inputFileDelimiter) {
		this.inputFileDelimiter = inputFileDelimiter;
	}
	public String getLastSavedFilePath() {
		return lastSavedFilePath;
	}
	public void setLastSavedFilePath(String lastSavedFilePath) {
		this.lastSavedFilePath = lastSavedFilePath;
	}
	public String getFileMakerExportListCol() {
		return fileMakerExportListCol;
	}
	public void setFileMakerExportListCol(String fileMakerExportListCol) {
		this.fileMakerExportListCol = fileMakerExportListCol;
	}
	public List<String> getFileMakerExportListColAsList() {
		if (fileMakerExportListCol != null) {
			return Arrays.asList(fileMakerExportListCol.split(","));
		} else {
			return new ArrayList<String>();
		}
	}
	public List<String> getVisibleColumns() {
		if (visibleColumns != null) {
			return new LinkedList<String>(Arrays.asList(visibleColumns.split(";")));
		} else {
			return new LinkedList<String>();
		}
	}
	public void setVisibleColumns(List<String> visibleColumns) {
		Collections.replaceAll(visibleColumns, ";", ",");
		this.visibleColumns = String.join(";", visibleColumns);
	}
	public Boolean getAdmin() {
		return checkNull(admin);
	}
	public void setAdmin(Boolean admin) {
		this.admin = admin;
	}

	public String getLastSavedReportPath() {
		return lastSavedReportPath;
	}
	public void setLastSavedReportPath(String lastSavedReportPath) {
		this.lastSavedReportPath = lastSavedReportPath;
	}


	public Integer getIgvPort() {
		return igvPort;
	}

	public void setIgvPort(Integer igvPort) {
		this.igvPort = igvPort;
	}

	public String getIgvPath() {
		return igvPath;
	}

	public void setIgvPath(String igvPath) {
		this.igvPath = igvPath;
	}

	public String getIgvStarter() {
		return igvStarter;
	}

	public void setIgvStarter(String igvStarter) {
		this.igvStarter = igvStarter;
	}

	public String getBamFileDirectory() {
		return bamFileDirectory;
	}

	public void setBamFileDirectory(String bamFileDirectory) {
		this.bamFileDirectory = bamFileDirectory;
	}

	public String getIgvRefFilePath() {
		return igvRefFilePath;
	}

	public void setIgvRefFilePath(String igvRefFilePath) {
		this.igvRefFilePath = igvRefFilePath;
	}

	public LocalDate getLastCheckedPrimer() {
		if (lastCheckedPrimer == null) 
			return LocalDate.now().minusYears(100);
		else
			return lastCheckedPrimer;
	}

	public void setLastCheckedPrimer(LocalDate lastCheckedPrimer) {
		this.lastCheckedPrimer = lastCheckedPrimer;
	}

	public String getClinvarApiKey() {
		return clinvarApiKey;
	}

	public void setClinvarApiKey(String clinvarApiKey) {
		this.clinvarApiKey = clinvarApiKey;
	}
	
	
	
	
	
	
	
	
}
