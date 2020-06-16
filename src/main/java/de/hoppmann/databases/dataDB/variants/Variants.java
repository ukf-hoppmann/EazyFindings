package de.hoppmann.databases.dataDB.variants;

import javax.persistence.Entity;

@Entity
public class Variants {

	private Integer start;
	private Integer end;
	private Integer chr;
	
	
	
	public Integer getStart() {
		return start;
	}
	public void setStart(Integer start) {
		this.start = start;
	}
	public Integer getEnd() {
		return end;
	}
	public void setEnd(Integer end) {
		this.end = end;
	}
	public Integer getChr() {
		return chr;
	}
	public void setChr(Integer chr) {
		this.chr = chr;
	}
	
	
	
	
	
}
