
package main;

	import gui.Auto.AutoControl;
import gui.guiFahrzeuguebersicht.FahrzeuguebersichtControl;

	import javafx.application.Application;
	import javafx.stage.Stage;

	public class Main extends Application {
	                      
	    @Override
	    public void start(Stage primaryStage) {

	        new AutoControl(primaryStage);
	        Stage fensterFahrzeuguebersicht = new Stage();

	        new FahrzeuguebersichtControl(
	                fensterFahrzeuguebersicht);
	    }

	    public static void main(String[] args) {

	        launch(args);
	    }
	}

	
	
	/*
	 * TeestFall: 
	 * E-AS-123
	 *  Opel
	 *   Mokka
	 *   64
	 * 13.12.2026-16.12.2026 
	 * 18.12.2026-23.12.2026
	 */
	