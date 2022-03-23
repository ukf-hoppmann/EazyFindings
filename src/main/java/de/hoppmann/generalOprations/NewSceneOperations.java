package de.hoppmann.generalOprations;

import java.util.List;

import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.Window;

public class NewSceneOperations {
	
	
	
	
	
	public static Screen getCurrentScreen(Window w) {
		List<Screen> screens = Screen.getScreens();
		List<Screen> screenList = Screen.getScreensForRectangle(w.getX(), w.getY(), 1, 1);
		Screen curScreen = screenList.get(0);
//		System.out.println(screenList.size());
//		System.out.println(screens.contains(curScreen));
		
		return screens.get(screens.indexOf(curScreen));
	}
	
	
	public static void centerOnCurrentScreen(Stage origStage, Stage newStage) {
//		Stage stage = (Stage) origWindow;
//		List<Screen> screens = Screen.getScreens();
		Screen origScreen = Screen.getScreensForRectangle(origStage.getX(), origStage.getY(), 1, 1).get(0);
		
		
		
		System.out.println(origScreen.getBounds().getMinX());
		System.out.println(origScreen.getBounds().getMinY());
//		
//		
		newStage.setY(origScreen.getBounds().getMinY());
		newStage.setX(origScreen.getBounds().getMinX());
//		
////		newStage.setY(origStage.getY());
////		newStage.setX(origStage.getX());
//		newStage.centerOnScreen();
		
		
		
		//		System.out.println(screenList.size());
//		System.out.println(screens.contains(curScreen));
		
//		System.out.println(screens.indexOf(curScreen));
//		
//		System.out.println(curScreen.getBounds().getMinX());
		
//		stage.setY(curScreen.getBounds().getMinY());
//		stage.setX(screens.get(2).getBounds().getMinX());
//		stage.centerOnScreen();
	}
	
	

}