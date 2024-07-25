package de.hoppmann.testing;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.jupiter.api.Test;

import de.hoppmann.gui.modelsAndData.browseViewData.ClinvarData;
import de.hoppmann.gui.modelsAndData.browseViewData.ExtractClinvarDataFromApi;

class TestClassTest {

	@Test
	void test() {
		
		
//		TestClass tester = new TestClass();
//		tester.printMethod();
		
//		MenuItemActions actions = new MenuItemActions(null);
//		actions.fileOpenFromDbItem();
		
		
		
		String chr = "1";
		String start = "94463488";
		String end = "94463488";

		
		try {
			
			
			ExtractClinvarDataFromApi clinvarData = new ExtractClinvarDataFromApi(chr, start, end);
			List<ClinvarData> data = clinvarData.fetch();
			
			data.stream().forEach(e -> {
				System.out.println(e.getVariant());
				System.out.println(e.getClinvarSignificance());
				System.out.println(e.getTraitNames());
				System.out.println(e.getMolecularConsequence());
				System.out.println(e.getLastEvaluated());
				System.out.println("###########");
			});
			
		} catch (IOException | InterruptedException | URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}


//
//	@Test
//	void misc() {
//		ClinVarData data = new ClinVarData();
//		data.setVariant("HOHOHOOOHO");
//		data.append("HI", "variant");
//		System.out.println(data.getVariant());
//	}
//






}




//Gson gson = new GsonBuilder().setPrettyPrinting().create();
//JsonElement je = JsonParser.parseString(response.body());
//String prettyJson = gson.toJson(je);

