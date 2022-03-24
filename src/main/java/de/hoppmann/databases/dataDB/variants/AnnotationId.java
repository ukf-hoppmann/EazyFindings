package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Index;
import javax.persistence.Table;

@Embeddable
@Table(name = "annotationId",  indexes = {@Index(columnList = "chr,start,stop,ref,alt", name = "annotationIdIdx")})
public class AnnotationId implements Serializable {
	

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2008040944073332990L;
	@Column(columnDefinition = "varchar(10)")
	private String chr;
	private Integer start;
//	@Column(name = "end")
	private Integer stop;
	@Column(columnDefinition = "varchar(100)")
	private String ref;
	@Column(columnDefinition = "varchar(100)")
	private String alt;
	
	public AnnotationId() {}
	
	public AnnotationId(String chr, Integer start, Integer end, String ref, String alt) {
		this.chr = chr;
		this.start = start;
		this.stop = end;
		this.ref = ref;
		this.alt = alt;
	}
	
	

	public Integer getStart() {
		return start;
	}

	public void setStart(Integer start) {
		this.start = start;
	}

	public Integer getStop() {
		return stop;
	}

	public void setStop(Integer end) {
		this.stop = end;
	}

	public String getRef() {
		return ref;
	}

	public void setRef(String ref) {
		this.ref = ref;
	}

	public String getAlt() {
		return alt;
	}

	public void setAlt(String alt) {
		this.alt = alt;
	}

	public String getChr() {
		return chr;
	}

	public void setChr(String chr) {
		this.chr = chr;
	}
	
	
	

}
