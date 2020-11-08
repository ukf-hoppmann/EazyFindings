package de.hoppmann.gui.modelsAndData;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Annotations;
import de.hoppmann.databases.dataDB.variants.Variants;
import de.hoppmann.databases.geneInfoDB.CCDS;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.OMIM;

public class InputRepositoryData {
	
	
	private Map<String, Variants> patIdVariantsMap;
	private Annotations annotations;
	private Integer multiplyer;
	private String evidences;
	private Boolean keep = false;
	
	
	private Integer AD;
	private Integer AR;
	private Integer XLD;
	private Integer XLR;
	private String omimPhenotypes;
	private String omimPhenoId;
	private String omimGeneId;
	
	
	private Integer transLen;

	
	

	public InputRepositoryData (Map<String, Variants> patIdVariantsMap, Annotations annotations) {
		this.patIdVariantsMap = patIdVariantsMap;
		this.annotations = annotations;
		
		retrieveOmimData();
		retrieveCcdsData();
		
	}

	
	
	
	
	
	
	public Integer getGeneMultiplyer() {
		if (transLen != null)
			return transLen / 250;
		else 
			return 0;
	}
	
	
	
	
	
	
	public String getFullMoiAsString () {
    	List<String> fullMoiList = new LinkedList<String>();    	
    	
    	if (AD == 1)
    		fullMoiList.add("AD");
    	if (AR == 1)
    		fullMoiList.add("AR");
    	if (XLR == 1)
    		fullMoiList.add("XLR");
    	if (XLD == 1)
    		fullMoiList.add("XLD");
    	
    	return String.join(", ", fullMoiList);
    }
	
	
	
	private void retrieveOmimData () {


		GeneInfoDB geneInfoDb = DbConnectionHolder.getInstance().getGeneInfoDB();
		Set<String> geneSet = new HashSet<String>(Arrays.asList(annotations.getGeneName().split(",")));
		List<String> omimPhenoList = new LinkedList<String>();
		List<String> omimPhenoIdList = new LinkedList<String>();
		List<String> omimGeneIdList = new LinkedList<String>();
		for (String curGene : geneSet) {
			List<OMIM> omimList = geneInfoDb.getOmimInfoByGene(curGene);
			for (OMIM curOmim : omimList) {
				if (curOmim.getAD() == 1)
					AD = 1;
				if (curOmim.getAR() == 1)
					AR = 1;
				if (curOmim.getXLD() == 1)
					XLD = 1;
				if (curOmim.getXLR() == 1)
					XLR = 1;

				if (curOmim.getPhenotypes() != null && !curOmim.getPhenotypes().equals(""))
					omimPhenoList.add(curOmim.getPhenotypes());

				if (curOmim.getPhenoMimId() != null && !curOmim.getPhenoMimId().equals(""))
					omimPhenoIdList.add(curOmim.getPhenoMimId());

				if (curOmim.getOmimGeneId() != null)
					omimGeneIdList.add(curOmim.getOmimGeneId().toString());
			}
		}

		omimPhenotypes = String.join(";", omimPhenoList);
		omimPhenoId = String.join(", ", omimPhenoIdList);
		omimGeneId = String.join(", ", omimGeneIdList);

	}
    
    
    
    
    
    private void retrieveCcdsData () {
    	GeneInfoDB geneInfoDB = DbConnectionHolder.getInstance().getGeneInfoDB();
    	Set<String> geneSet = new HashSet<String>(Arrays.asList(annotations.getGeneName().split(",")));
    	Set<Integer> geneLengthSet = new HashSet<Integer>();
    	
    	
    	for (String curGene : geneSet) {
    		List<CCDS> ccdsList = geneInfoDB.getCCDSinfoByGene(curGene);
    		for (CCDS curCcds : ccdsList) {
    			
    			if (curCcds.getCds_length() != null)
    				geneLengthSet.add(curCcds.getCds_length());
    			
    			
    		}
    	}
    	
    	if (geneLengthSet.size() > 0)
    		transLen = Collections.max(geneLengthSet);
    	
    }
	
	
	
	
	
	
	
	
	
	
	
	
	public Boolean getKeep() {
		return keep;
	}

	public void setKeep(Boolean keep) {
		this.keep = keep;
	}

	public Integer getAD() {
		return AD;
	}

	public void setAD(Integer aD) {
		AD = aD;
	}

	public Integer getAR() {
		return AR;
	}

	public void setAR(Integer aR) {
		AR = aR;
	}

	public Integer getXLD() {
		return XLD;
	}

	public void setXLD(Integer xLD) {
		XLD = xLD;
	}

	public Integer getXLR() {
		return XLR;
	}

	public void setXLR(Integer xLR) {
		XLR = xLR;
	}

	public String getOmimPhenotypes() {
		return omimPhenotypes;
	}

	public void setOmimPhenotypes(String omimPhenotypes) {
		this.omimPhenotypes = omimPhenotypes;
	}

	public String getOmimPhenoId() {
		return omimPhenoId;
	}

	public void setOmimPhenoId(String omimPhenoId) {
		this.omimPhenoId = omimPhenoId;
	}

	public String getOmimGeneId() {
		return omimGeneId;
	}

	public void setOmimGeneId(String omimGeneId) {
		this.omimGeneId = omimGeneId;
	}

	public Integer getTransLen() {
		return transLen;
	}

	public void setTransLen(Integer transLen) {
		this.transLen = transLen;
	}

	public Annotations getAnnotations() {
		return annotations;
	}

	public void setAnnotations(Annotations annotations) {
		this.annotations = annotations;
	}

	public Integer getMultiplyer() {
		return multiplyer;
	}

	public void setMultiplyer(Integer multiplyer) {
		this.multiplyer = multiplyer;
	}

	public String getEvidences() {
		return evidences;
	}

	public void setEvidences(String evidences) {
		this.evidences = evidences;
	}

	public Map<String, Variants> getPatIdVariantsMap() {
		return patIdVariantsMap;
	}

	public void setPatIdVariantsMap(Map<String, Variants> patIdVariantsMap) {
		this.patIdVariantsMap = patIdVariantsMap;
	}
	
	
	
	
}
