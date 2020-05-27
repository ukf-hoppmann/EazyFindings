package de.hoppmann.databases.configDB.reportSniplets;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;


@Entity 
public class GeneSniplets {
	
	@EmbeddedId
	private SnipletId id;
	
	private String sniplet;
	
	private String lastModified;

	public SnipletId getId() {
		if (id == null) {
			id = new SnipletId();
		}
		return id;
	}

	public void setId(SnipletId id) {
		this.id = id;
	}

	public String getSniplet() {
		return sniplet;
	}

	public void setSniplet(String sniplet) {
		this.sniplet = sniplet;
	}

	public String getLastModified() {
		return lastModified;
	}

	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}
	
	
	
	

}
