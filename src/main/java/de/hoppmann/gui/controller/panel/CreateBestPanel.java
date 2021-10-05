package de.hoppmann.gui.controller.panel;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.panels.Panel;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;
import de.hoppmann.databases.geneInfoDB.RefSeqCCDS;

public class CreateBestPanel {

	private Panel panel;
	private Integer initialMaxSize;
	private Integer initialMaxMultiplyer;
	private Integer initialLength = 0;
	private Integer requiredMultiplyer = 0;
	private Set<String> requiredSet = new HashSet<String>();
	private Map<String, Integer> fullMap = new HashMap<String, Integer>();
	private Map<Integer, String> sizeMap = new HashMap<Integer, String>();
	private GeneInfoDB geneInfoDB = DbConnectionHolder.getInstance().getGeneInfoDB();
	private Boolean bothRestrictions;


	public Set<String> create(Panel panel, List<String> findingsGenes, List<String> excludedGenes, Integer maxPanelSize, Integer maxMultiplyer, String optimizationRule, Boolean bothRestrictions) {
		this.panel = panel;
		this.initialMaxSize = maxPanelSize;
		this.initialMaxMultiplyer = maxMultiplyer;
		this.bothRestrictions = bothRestrictions;

		if (panel.getRequiredGenesAsSet() == null) {
			return null;
		}

		Set<String> bestGeneSet = null;
		switch (optimizationRule) {
		case "Panel Size":
			prepareInitialMaps(findingsGenes, excludedGenes);
			bestGeneSet = maximizePanelSize();
			break;

		case "Multiplyer":
			prepareInitialMaps(findingsGenes, excludedGenes);
			bestGeneSet = maximizeMultiplyer();
			break;
		}
		return bestGeneSet;
	}




	private List<Integer> sumSizes (int initialIndex, int maxSize, List<Integer> geneSizes) {
		List<Integer> usedSizes = new LinkedList<Integer>();
		int tmpSize = 0;
		for (int index = initialIndex; index < geneSizes.size(); index++) {
			if (geneSizes.get(index) > 0 && (tmpSize + geneSizes.get(index)) <= maxSize) {
				usedSizes.add(geneSizes.get(index));
				tmpSize += geneSizes.get(index);
			}
		}
		return usedSizes;
	}



	private List<Integer> sumMulitplyer (int initialIndex, int maxMultiplyer, List<Integer> geneSizes) {

		List<Integer> usedSizes = new LinkedList<Integer>();
		int tmpMulitplyer = 0;
		for (int index = initialIndex; index < geneSizes.size(); index++) {
			if (geneSizes.get(index) > 0 && (tmpMulitplyer + (geneSizes.get(index) / 250)) <= maxMultiplyer) {
				usedSizes.add(geneSizes.get(index));
				tmpMulitplyer += geneSizes.get(index) / 250;
			}
		}

		return usedSizes;
	}




	private Set<String> maximizeMultiplyer(){

		int maxMultiplyer = initialMaxMultiplyer - requiredMultiplyer;
		int maxSize = initialMaxSize - initialLength;

		List<Integer> geneSizes = new LinkedList<Integer>(sizeMap.keySet());
		Collections.sort(geneSizes, Collections.reverseOrder());


		List<Integer> bestCombination = new LinkedList<Integer>();
		int bestMultiplyer = 0;


		if (bothRestrictions) {
			for (int i = 0; i < geneSizes.size(); i++) {
				List<Integer> usedSizes = sumSizes(i, maxSize, geneSizes);
				List<Integer> multiplyer = new LinkedList<Integer>();
				for (int size : usedSizes) {
					multiplyer.add(size / 250);
				}
				int sumOfMultiplyer = multiplyer.stream().mapToInt(Integer::intValue).sum();
				if (sumOfMultiplyer > bestMultiplyer && sumOfMultiplyer <= maxMultiplyer) {
					bestMultiplyer = sumOfMultiplyer;
					bestCombination = usedSizes;
				}
			}
		} else {

			for (int i = 0; i < geneSizes.size(); i++) {
				List<Integer> usedSizes = sumMulitplyer(i, maxMultiplyer, geneSizes);
				List<Integer> multiplyer = new LinkedList<Integer>();
				for (int size : usedSizes) {
					multiplyer.add(size / 250);
				}
				int sumOfMultiplyer = multiplyer.stream().mapToInt(Integer::intValue).sum();
				if (sumOfMultiplyer > bestMultiplyer && sumOfMultiplyer <= maxMultiplyer) {
					bestMultiplyer = sumOfMultiplyer;
					bestCombination = usedSizes;
				}
			}
		}
		Set<String> bestGeneSet = new HashSet<String>();
		bestGeneSet.addAll(requiredSet);
		for (Integer curSize : bestCombination) {
			bestGeneSet.add(sizeMap.get(curSize));
		}
		return bestGeneSet;
	}








	private Set<String> maximizePanelSize () {


		int maxSize = initialMaxSize - initialLength;

		List<Integer> geneSizes = new LinkedList<Integer>(sizeMap.keySet());
		Collections.sort(geneSizes, Collections.reverseOrder());

		List<Integer> bestCombination = new LinkedList<Integer>();
		int leastReaminingBases = maxSize;

		for (int i = 0; i < geneSizes.size(); i++) {
			List<Integer> usedSizes = sumSizes(i, maxSize, geneSizes);
			Integer remainingBases = maxSize - usedSizes.stream().mapToInt(Integer::intValue).sum();

			if (remainingBases <= leastReaminingBases) {
				leastReaminingBases = remainingBases;
				bestCombination = usedSizes;
			}
		}


		Set<String> bestGeneSet = new HashSet<String>();
		bestGeneSet.addAll(requiredSet);
		for (Integer curSize : bestCombination) {
			bestGeneSet.add(sizeMap.get(curSize));
		}
		return bestGeneSet;

	}








	private void prepareInitialMaps (List<String> findingsGeneList, List<String> excludedGenes) {



		// prepare map containing all gene sizes
		for (String curGenen : panel.getGeneNamesAsSet()) {
			List<RefSeqCCDS> ccdsList = geneInfoDB.getRefSeqCcdsInfoByGene(curGenen);
			Set<Integer> lengthSet = new HashSet<Integer>();
			Set<Integer> hgmdLengthSet = new HashSet<Integer>();

			for (RefSeqCCDS curCcds : ccdsList) {
				lengthSet.add(curCcds.getTranscriptLength());
				if (curCcds.getInHgmd()) {
					hgmdLengthSet.add(curCcds.getTranscriptLength());
				}
			}

			if (hgmdLengthSet.size() > 0) {
				fullMap.put(curGenen, Collections.max(hgmdLengthSet));
			} else if (lengthSet.size() > 0) {
				fullMap.put(curGenen, Collections.max(lengthSet));
			} else {
				fullMap.put(curGenen, 0);
			}
		}


		// divide full map in map conatinaing initial genes and reaminding genes
		requiredSet.addAll(panel.getRequiredGenesAsSet());
		requiredSet.addAll(findingsGeneList);

		for (String requiredGene : requiredSet) {
			if (fullMap.containsKey(requiredGene)) {
				initialLength += fullMap.get(requiredGene);
				requiredMultiplyer += fullMap.get(requiredGene) / 250;
				fullMap.remove(requiredGene);
			}
		}
		// remove genelength 0 if not in required genes
		fullMap.values().removeIf(value -> value == 0);

		// reduce map by genes that are to long to be added and genes that are marked to be excluded
		Integer difference = initialMaxSize - initialLength;
		List<String> toRemove = new LinkedList<String>();
		toRemove.addAll(excludedGenes);
		for (String key : fullMap.keySet()) {
			if (fullMap.get(key) > difference) {
				toRemove.add(key);
			}
		}

		for (String key : toRemove) {
			fullMap.remove(key);
		}

		// prepare map containing sizes as key and genes as values
		for (String key : fullMap.keySet()) {
			sizeMap.put(fullMap.get(key), key);
		}



	}





}
