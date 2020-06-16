package de.hoppmann.databases.dataDB.variants;

import java.io.Serializable;

import javax.persistence.Embeddable;

@SuppressWarnings("serial")
@Embeddable
public class VariantId implements Serializable{

	
	
		private Integer chr;
		private Integer start;
		private Integer end;
		private String ref;
		private String alt;
		
		public VariantId() {}
		
		public VariantId(Integer chr, Integer start, Integer end, String ref, String alt) {
			this.chr = chr;
			this.start = start;
			this.end = end;
			this.ref = ref;
			this.alt = alt;
		}

		public Integer getChr() {
			return chr;
		}

		public void setChr(Integer chr) {
			this.chr = chr;
		}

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
		
		
		
}
