package de.hoppmann.databases.geneInfoDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "CCDS_refSeq")
public class RefSeqCCDS {

	@Id
	private int id;
	@Column(name = "ccdsId")
	private String ccdsId;
	@Column(name = "refSeqId")
	private String refSeqId;
	@Column(name = "geneName")
	private String geneName;
	@Column(name = "inHGMD")
	private int inHgmd;
	@Column(name = "transcriptLength")
	private Integer transcriptLength;


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCcdsId() {
		return ccdsId;
	}
	public void setCcdsId(String ccdsId) {
		this.ccdsId = ccdsId;
	}
	public String getRefSeqId() {
		return refSeqId;
	}
	public void setRefSeqId(String refSeqId) {
		this.refSeqId = refSeqId;
	}
	public String getGeneName() {
		return geneName;
	}
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	public Integer getTranscriptLength() {
		return transcriptLength;
	}
	public void setTranscriptLength(Integer transcriptLength) {
		this.transcriptLength = transcriptLength;
	}
	public Boolean getInHgmd() {
		if (inHgmd == 1)
			return true;
		else
			return false;
	}

	public void setInHgmd(Boolean inHgmd) {
		if (inHgmd)
			this.inHgmd = 1;
		else
			this.inHgmd = 0;
	}


}
