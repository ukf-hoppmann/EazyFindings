package de.hoppmann.dataReadIn;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import de.hoppmann.databases.dataDB.variants.Annotation;

public class CheckSpliceSites  {



	Annotation annotation;
	int allSSPredCount = 0;
	int ssPred15Count = 0;
	int ssPred45Count = 0;


	public CheckSpliceSites(Annotation annotation) {
		this.annotation = annotation;
		
		Double entScoreResult = checkEntScore();
		Double nnScoreResult = checkNNScore();
		Double gsScoreResult = checkGsScore();
		Double ssfScoreResult = checkSSFScore();


		checkReducktion(entScoreResult);
		checkReducktion(nnScoreResult);
		checkReducktion(gsScoreResult);
		checkReducktion(ssfScoreResult);
		
		annotation.setAllSSPredictions(allSSPredCount);
		annotation.setSsPred15(ssPred15Count);
		annotation.setSsPred45(ssPred45Count);

		if (allSSPredCount > 0) 
			annotation.setSsPred15Dec(ssPred15Count / (allSSPredCount * 1.0));
		else 
			annotation.setSsPred15Dec(0.0);
		
		if (allSSPredCount > 0)
			annotation.setSsPred45Dec(ssPred45Count / (allSSPredCount * 1.0));
		else
			annotation.setSsPred45Dec(0.0);
	}





	protected void checkReducktion(Double score) {

		double smallThresh = 0.85;
		double bigThresh = 0.55;

		if (!score.isNaN()) {
			allSSPredCount++;
		}

		if (score < bigThresh) {
			ssPred15Count++;
			ssPred45Count++;
		} else if (score < smallThresh) {
			ssPred15Count++;
		}

	}



	private List<Double> getScoreAsDouble (String scoreString) {
		List<Double> doubleList = new LinkedList<>();
		if (scoreString != null) {
			String[] splitString = scoreString.split(",");
		
			for (String curSplit : splitString) {
				try {
					doubleList.add(Double.parseDouble(curSplit));
				} catch (Exception e) {
					// TODO: handle exception
				}
			}
		}

		return doubleList;

	}



	private Double getMinPercent (List<Double> varScore, List<Double> wtScore) {
		Set<Double> percent = new HashSet<>();
		for (int index = 0; index < varScore.size(); index++) {
			percent.add(varScore.get(index) / wtScore.get(index));
		}

		if (percent.size() >0) {
			return Collections.min(percent);
		} else {
			return 1.0;
		}

	}



	protected double checkSSFScore () {

		List<Double> varSSFScoreList = getScoreAsDouble(annotation.getVarSsfScore());
		List<Double> wtSSFcoreList = getScoreAsDouble(annotation.getWtSsfScore());

		return getMinPercent(varSSFScoreList, wtSSFcoreList);

	}







	protected double checkGsScore () {

		List<Double> varGsScoreList = getScoreAsDouble(annotation.getVarGsScore());
		List<Double> wtGsScoreList = getScoreAsDouble(annotation.getWtGsScore());

		return getMinPercent(varGsScoreList, wtGsScoreList);

	}









	protected double checkNNScore () {

		List<Double> varNNScoreList = getScoreAsDouble(annotation.getVarNnsScore());
		List<Double> wtNNScoreList = getScoreAsDouble(annotation.getWtNnsScore());

		return getMinPercent(varNNScoreList, wtNNScoreList);

	}







	protected double checkEntScore() {


		List<Double> varMaxEntScoreList = getScoreAsDouble(annotation.getVarMaxEntScore());
		List<Double> wtMaxEntScoreList = getScoreAsDouble(annotation.getWtMaxEntScore());

		return getMinPercent(varMaxEntScoreList, wtMaxEntScoreList);

	}









}
