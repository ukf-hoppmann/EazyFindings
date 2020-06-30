package de.hoppmann.databases.dataDB.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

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
public class User {

	
//	private int idCol;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "userName", unique = true)
	@NotNull
	private String userName;
	
	
	private String lastUsedFilePath;
	private String lastSavedFilePath;
	private String zygocityPrefix;
	private String inputFileDelimiter = "\t";
	private String fileMakerExportListCol;
	private String visibleColumns;
	
	
	
	
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
	public String getZygocityPrefix() {
		return zygocityPrefix;
	}
	public void setZygocityPrefix(String zygocityPrefix) {
		this.zygocityPrefix = zygocityPrefix;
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
		return Arrays.asList(fileMakerExportListCol.split(","));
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
		
	
	
	
	
	
}
