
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
