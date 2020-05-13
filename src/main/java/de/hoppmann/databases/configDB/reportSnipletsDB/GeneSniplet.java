package de.hoppmann.databases.configDB.reportSnipletsDB;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;


@Entity 
@Table(name = "findingsSniplets")
public class GeneSniplet {
	
	@EmbeddedId
	private SnipletId id;
	
	private String sniplet;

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
	

	
	

}
