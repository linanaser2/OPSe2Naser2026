package gui.Auto;

	import java.io.IOException;

	import business.Auto;
	import business.AutoModel;
	import javafx.stage.Stage;

	public class AutoControl {

	    private AutoModel autoModel;
	    private AutoView autoView;

	    public AutoControl(Stage primaryStage) {

	        this.autoModel = AutoModel.getInstance();

	        this.autoView =
	            new AutoView(primaryStage, autoModel, this);
	    }

	    public void nehmeAutoAuf(
	            String kennzeichen,
	            String typ,
	            String modell,
	            String tagespreis,
	            String vermietetVonBis) {

	        try {
	            autoModel.setAuto(new Auto(
	                kennzeichen,
	                typ,
	                modell,
	                Float.parseFloat(tagespreis),
	                vermietetVonBis.split(";")));

	            //autoView.zeigeInformationsfensterAn(
	            //    "Das Auto wurde aufgenommen!");

	        } catch (Exception exc) {

	            autoView.zeigeFehlermeldungsfensterAn(
	                exc.getMessage());
	        }
	    }

	    public void leseAusDatei(String typ) {

	        try {
	            autoModel.leseAusDatei(typ);

	            //autoView.zeigeInformationsfensterAn(
	            //    "Das Auto wurde gelesen!");

	        } catch (IOException exc) {

	            autoView.zeigeFehlermeldungsfensterAn(
	                "IOException beim Lesen!");

	        } catch (Exception exc) {

	            autoView.zeigeFehlermeldungsfensterAn(
	                "Unbekannter Fehler beim Lesen!");
	        }
	    }

	    public void schreibeAutosInCsvDatei() {

	        try {
	            autoModel.schreibeAutosInCsvDatei();

	            autoView.zeigeInformationsfensterAn(
	                "Die Autos wurden gespeichert!");

	        } catch (IOException exc) {

	            autoView.zeigeFehlermeldungsfensterAn(
	                "IOException beim Speichern!");

	        } catch (Exception exc) {

	            autoView.zeigeFehlermeldungsfensterAn(
	                "Unbekannter Fehler beim Speichern!");
	        }
	    }
	}

		