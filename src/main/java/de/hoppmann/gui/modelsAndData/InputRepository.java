/**
 * 
 */
package de.hoppmann.gui.modelsAndData;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hoppmann.dataReadIn.HeaderNaming;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.Variant;

/**
 * @author hoppmann
 *	
 *	This class holds the input files read in
 */
public class InputRepository {



	//	private List<String> header = new LinkedList<String>();
	private List<String> allVarList = new LinkedList<String>();
	private Set<String> inputPatIds = new HashSet<String>();
	private List<InputRepositoryData> rowDataList = new ArrayList<InputRepositoryData>();
	private static InputRepository instance;
	private boolean fromDB;




	private InputRepository () {}

	public static synchronized InputRepository getInstance () {

		if (InputRepository.instance == null) {
			InputRepository.instance = new InputRepository();
		}
		return instance;

	}

	public void clear() {
		InputRepository.instance = new InputRepository();
	}



	private void prepareAllVarList() {
		allVarList = HeaderNaming.GET_ALL_VAR_LIST();

		if (rowDataList.size() > 0) {
			for (String curPat : getPatIds()) {
				allVarList.add("gtType " + curPat);
				allVarList.add("gtDepth " + curPat);
			}
		}
	}



	public void addRow (Map<String, Variant> mapIdVariantsMap, Annotation annotations) {
		rowDataList.add(new InputRepositoryData(mapIdVariantsMap, annotations));
	}

	public void addRow (Map<String, Variant> mapIdVariantsMap, Annotation annotations, boolean selected) {
		rowDataList.add(new InputRepositoryData(mapIdVariantsMap, annotations));
	}


	//	public List<String> getHeader() {
	//		return header;
	//	}

	//	public void setHeader(List<String> header) {
	//		this.header = header;
	//	}


	public List<InputRepositoryData> getRowDataList() {
		return rowDataList;
	}

	public void setRowDataList(List<InputRepositoryData> rowDataList) {
		this.rowDataList = rowDataList;
	}



	public Set<String> getPatIds() {
		if (rowDataList.size() > 0) {
			return rowDataList.iterator().next().getPatIdVariantsMap().keySet();
		} else {
			return new HashSet<String>();
		}
	}


	public Set<String> getInputPatIds() {
		return inputPatIds;
	}

	public List<String> getAllVarList() {
		prepareAllVarList();
		return allVarList;
	}

	public boolean isFromDB() {
		return fromDB;
	}

	public void setFromDB(boolean fromDB) {
		this.fromDB = fromDB;
	}








}
