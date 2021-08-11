package de.hoppmann.databases.dataDB.laboratory;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.sun.istack.NotNull;

@Entity
public class PrimerAnnotation {

	@Id
	private Long primerAnnotationId;
	
	@NotNull
	private String primerName;
	private String sequence;
	private String lotNumber;
	
	@Temporal(TemporalType.DATE)
	private Date entryDate;

	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "primerGeneId")
	private PrimerGene primerGene;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public PrimerGene getPrimerGene() {
		return primerGene;
	}

	public void setPrimerGene(PrimerGene primerGene) {
		this.primerGene = primerGene;
	}

	public Long getPrimerAnnotationId() {
		return primerAnnotationId;
	}

	public void setPrimerAnnotationId(Long primerAnnotationId) {
		this.primerAnnotationId = primerAnnotationId;
	}

	public String getPrimerName() {
		return primerName;
	}

	public void setPrimerName(String primerName) {
		this.primerName = primerName;
	}

	public String getSequence() {
		return sequence;
	}

	public void setSequence(String sequence) {
		this.sequence = sequence;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public Date getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}
	
	
	
	
	
	
}
