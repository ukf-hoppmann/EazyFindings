/**
 * 
 */
package de.hoppmann.databases.geneInfoDB;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * @author hoppmann
 *
 */

@Entity(name = "DbNSFP")
public class DbNSFP {
	
	@Id
	private int id;
	
	@Column(name = "gene")
	private String geneName;
	
	private String ensemblGene;
	private String entrezGeneId;
	private String ccdsId;
	private String refseqId;
	private String ucscId;
	private String mimId;
	private String functionDescription;
	private String diseaseDescription;
	private String traitAssociationGwas;
	private String goBiologicalProcess;
	private String goCellularComponent;
	private String goMolecularFunction;
	private String hiPred;
	private String knownRecInfo;
	private String rvisExAC;
	private String rvisPercentileExAC;
	private String exacPli;
	private String gnomadPnull;
	private String exacDelScore;
	private String exacDupScore;
	private String exacCnvScore;
	private String mgiMouseGene;
	private String mgiMousePhenotype;
	
	
	
	
	
	
	
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * @return the geneName
	 */
	public String getGeneName() {
		return geneName;
	}
	/**
	 * @param geneName the geneName to set
	 */
	public void setGeneName(String geneName) {
		this.geneName = geneName;
	}
	/**
	 * @return the ensemblGene
	 */
	public String getEnsemblGene() {
		return ensemblGene;
	}
	/**
	 * @param ensemblGene the ensemblGene to set
	 */
	public void setEnsemblGene(String ensemblGene) {
		this.ensemblGene = ensemblGene;
	}
	/**
	 * @return the entrezGeneId
	 */
	public String getEntrezGeneId() {
		return entrezGeneId;
	}
	/**
	 * @param entrezGeneId the entrezGeneId to set
	 */
	public void setEntrezGeneId(String entrezGeneId) {
		this.entrezGeneId = entrezGeneId;
	}
	/**
	 * @return the ccdsId
	 */
	public String getCcdsId() {
		return ccdsId;
	}
	/**
	 * @param ccdsId the ccdsId to set
	 */
	public void setCcdsId(String ccdsId) {
		this.ccdsId = ccdsId;
	}
	/**
	 * @return the refseqId
	 */
	public String getRefseqId() {
		return refseqId;
	}
	/**
	 * @param refseqId the refseqId to set
	 */
	public void setRefseqId(String refseqId) {
		this.refseqId = refseqId;
	}
	/**
	 * @return the ucscId
	 */
	public String getUcscId() {
		return ucscId;
	}
	/**
	 * @param ucscId the ucscId to set
	 */
	public void setUcscId(String ucscId) {
		this.ucscId = ucscId;
	}
	/**
	 * @return the mimId
	 */
	public String getMimId() {
		return mimId;
	}
	/**
	 * @param mimId the mimId to set
	 */
	public void setMimId(String mimId) {
		this.mimId = mimId;
	}
	/**
	 * @return the functionDescription
	 */
	public String getFunctionDescription() {
		return functionDescription;
	}
	/**
	 * @param functionDescription the functionDescription to set
	 */
	public void setFunctionDescription(String functionDescription) {
		this.functionDescription = functionDescription;
	}
	/**
	 * @return the diseaseDescription
	 */
	public String getDiseaseDescription() {
		return diseaseDescription;
	}
	/**
	 * @param diseaseDescription the diseaseDescription to set
	 */
	public void setDiseaseDescription(String diseaseDescription) {
		this.diseaseDescription = diseaseDescription;
	}
	/**
	 * @return the traitAssociationGwas
	 */
	public String getTraitAssociationGwas() {
		return traitAssociationGwas;
	}
	/**
	 * @param traitAssociationGwas the traitAssociationGwas to set
	 */
	public void setTraitAssociationGwas(String traitAssociationGwas) {
		this.traitAssociationGwas = traitAssociationGwas;
	}
	/**
	 * @return the goBiologicalProcess
	 */
	public String getGoBiologicalProcess() {
		return goBiologicalProcess;
	}
	/**
	 * @param goBiologicalProcess the goBiologicalProcess to set
	 */
	public void setGoBiologicalProcess(String goBiologicalProcess) {
		this.goBiologicalProcess = goBiologicalProcess;
	}
	/**
	 * @return the goCellularComponent
	 */
	public String getGoCellularComponent() {
		return goCellularComponent;
	}
	/**
	 * @param goCellularComponent the goCellularComponent to set
	 */
	public void setGoCellularComponent(String goCellularComponent) {
		this.goCellularComponent = goCellularComponent;
	}
	/**
	 * @return the goMolecularFunction
	 */
	public String getGoMolecularFunction() {
		return goMolecularFunction;
	}
	/**
	 * @param goMolecularFunction the goMolecularFunction to set
	 */
	public void setGoMolecularFunction(String goMolecularFunction) {
		this.goMolecularFunction = goMolecularFunction;
	}
	/**
	 * @return the hiPred
	 */
	public String getHiPred() {
		return hiPred;
	}
	/**
	 * @param hiPred the hiPred to set
	 */
	public void setHiPred(String hiPred) {
		this.hiPred = hiPred;
	}
	/**
	 * @return the knownRecInfo
	 */
	public String getKnownRecInfo() {
		return knownRecInfo;
	}
	/**
	 * @param knownRecInfo the knownRecInfo to set
	 */
	public void setKnownRecInfo(String knownRecInfo) {
		this.knownRecInfo = knownRecInfo;
	}
	/**
	 * @return the rvisExAC
	 */
	public String getRvisExAC() {
		return rvisExAC;
	}
	/**
	 * @param rvisExAC the rvisExAC to set
	 */
	public void setRvisExAC(String rvisExAC) {
		this.rvisExAC = rvisExAC;
	}
	/**
	 * @return the rvisPercentileExAC
	 */
	public String getRvisPercentileExAC() {
		return rvisPercentileExAC;
	}
	/**
	 * @param rvisPercentileExAC the rvisPercentileExAC to set
	 */
	public void setRvisPercentileExAC(String rvisPercentileExAC) {
		this.rvisPercentileExAC = rvisPercentileExAC;
	}
	/**
	 * @return the exacPli
	 */
	public String getExacPli() {
		return exacPli;
	}
	/**
	 * @param exacPli the exacPli to set
	 */
	public void setExacPli(String exacPli) {
		this.exacPli = exacPli;
	}
	/**
	 * @return the gnomadPnull
	 */
	public String getGnomadPnull() {
		return gnomadPnull;
	}
	/**
	 * @param gnomadPnull the gnomadPnull to set
	 */
	public void setGnomadPnull(String gnomadPnull) {
		this.gnomadPnull = gnomadPnull;
	}
	/**
	 * @return the exacDelScore
	 */
	public String getExacDelScore() {
		return exacDelScore;
	}
	/**
	 * @param exacDelScore the exacDelScore to set
	 */
	public void setExacDelScore(String exacDelScore) {
		this.exacDelScore = exacDelScore;
	}
	/**
	 * @return the exacDupScore
	 */
	public String getExacDupScore() {
		return exacDupScore;
	}
	/**
	 * @param exacDupScore the exacDupScore to set
	 */
	public void setExacDupScore(String exacDupScore) {
		this.exacDupScore = exacDupScore;
	}
	/**
	 * @return the exacCnvScore
	 */
	public String getExacCnvScore() {
		return exacCnvScore;
	}
	/**
	 * @param exacCnvScore the exacCnvScore to set
	 */
	public void setExacCnvScore(String exacCnvScore) {
		this.exacCnvScore = exacCnvScore;
	}
	/**
	 * @return the mgiMouseGene
	 */
	public String getMgiMouseGene() {
		return mgiMouseGene;
	}
	/**
	 * @param mgiMouseGene the mgiMouseGene to set
	 */
	public void setMgiMouseGene(String mgiMouseGene) {
		this.mgiMouseGene = mgiMouseGene;
	}
	/**
	 * @return the mgiMousePhenotype
	 */
	public String getMgiMousePhenotype() {
		return mgiMousePhenotype;
	}
	/**
	 * @param mgiMousePhenotype the mgiMousePhenotype to set
	 */
	public void setMgiMousePhenotype(String mgiMousePhenotype) {
		this.mgiMousePhenotype = mgiMousePhenotype;
	}
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	

}
