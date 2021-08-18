package de.hoppmann.databases.dataDB.laboratory.primer;

import java.time.LocalDate;

import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.sun.istack.NotNull;

@Entity
@Table(indexes = {
		@Index(columnList = "entryDate", name = "entryDate_Idx"),
		@Index(name = "entryDate_dissmissed_Idx", columnList = "entryDate,dismissed")
		}, name = "primerAnnotation")
public class PrimerAnnotation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long primerAnnotationId;
	
	@NotNull
	private String primerName = "";
	private String sequence = "";
	private String lotNumber = "";
	private Integer numberOfAliquotes = -1;
	@Lob
	private String notes = "";
	
	@Basic
	private LocalDate entryDate;
	private Boolean dismissed = false;

	
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "primerGeneId", foreignKey = @ForeignKey(name = "FK_primerAnnotation_primerGene"))
	private PrimerGene primerGene;
	
	
	
	public PrimerAnnotation () {}
	
	public PrimerAnnotation (String primerName) {
		this.primerName = primerName;
	}
	
	
	
	
	
	
	
	
	
	
	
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

	public LocalDate getEntryDate() {
		return entryDate;
	}

	public void setEntryDate(LocalDate entryDate) {
		this.entryDate = entryDate;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Boolean getDismissed() {
		return dismissed;
	}

	public void setDismissed(Boolean dismissed) {
		this.dismissed = dismissed;
	}

	public Integer getNumberOfAliquotes() {
		return numberOfAliquotes;
	}

	public void setNumberOfAliquotes(Integer numberOfAliquotes) {
		this.numberOfAliquotes = numberOfAliquotes;
	}
	
	
}
