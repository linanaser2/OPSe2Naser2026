	 
	package gui.guiFahrzeuguebersicht;

	import business.Auto;
import business.AutoModel;
	import javafx.event.ActionEvent;
	import javafx.event.EventHandler;
	import javafx.scene.Scene;
	import javafx.scene.control.Button;
	import javafx.scene.control.Label;
	import javafx.scene.control.TextArea;
	import javafx.scene.control.Alert.AlertType;
	import javafx.scene.layout.Pane;
	import javafx.scene.text.Font;
	import javafx.stage.Stage;
	import ownUtil.MeldungsfensterAnzeiger;
	import ownUtil.ObserverVonNaser;

	public class FahrzeuguebersichtView implements ObserverVonNaser {

	    private FahrzeuguebersichtControl
	        fahrzeuguebersichtControl;

	    private AutoModel autosModel;

	    //---Anfang Attribute der grafischen Oberflaeche---

	    private Pane pane = new Pane();

	    private Label lblAnzeigeAutos =
	        new Label("Anzeige Autos");

	    private TextArea txtAnzeigeAutos = new TextArea();

	    private Button btnAnzeigeAutos =
	        new Button("Anzeige");

	    //---Ende Attribute der grafischen Oberflaeche---

	    public FahrzeuguebersichtView(
	            FahrzeuguebersichtControl
	                fahrzeuguebersichtControl,
	            Stage primaryStage,
	            AutoModel autosModel) {

	        Scene scene = new Scene(this.pane, 560, 340);

	        primaryStage.setScene(scene);
	        primaryStage.setTitle("Anzeige von Fahrzeugen");
	        primaryStage.show();

	        this.fahrzeuguebersichtControl =
	            fahrzeuguebersichtControl;

	        this.autosModel = autosModel;

	        this.initKomponenten();
	        this.initListener();

	        this.autosModel.addObserver(this);
	    }

	    private void initKomponenten() {

	        // Label

	        Font font = new Font("Arial", 20);

	        lblAnzeigeAutos.setLayoutX(310);
	        lblAnzeigeAutos.setLayoutY(40);
	        lblAnzeigeAutos.setFont(font);

	        lblAnzeigeAutos.setStyle(
	            "-fx-font-weight: bold;");

	        pane.getChildren().add(lblAnzeigeAutos);

	        // Textbereich

	        txtAnzeigeAutos.setEditable(false);
	        txtAnzeigeAutos.setLayoutX(310);
	        txtAnzeigeAutos.setLayoutY(90);
	        txtAnzeigeAutos.setPrefWidth(220);
	        txtAnzeigeAutos.setPrefHeight(185);

	        pane.getChildren().add(txtAnzeigeAutos);

	        // Button

	        btnAnzeigeAutos.setLayoutX(310);
	        btnAnzeigeAutos.setLayoutY(290);

	        pane.getChildren().add(btnAnzeigeAutos);
	    }

	    private void initListener() {

	        btnAnzeigeAutos.setOnAction(
	            new EventHandler<ActionEvent>() {

	                @Override
	                public void handle(ActionEvent e) {
	                    zeigeAutosAn();
	                }
	            });
	    }
	    
	    private void zeigeAutosAn() {

	        if (autosModel.getAutos().size() > 0) {

	            StringBuffer text = new StringBuffer();

	            for (Auto auto : autosModel.getAutos()) {
	                text.append(auto.gibAutoZurueck(' '));
	                text.append("\n");
	            }

	            this.txtAnzeigeAutos.setText(text.toString());

	        } else {

	            zeigeInformationsfensterAn(
	                "Bisher wurde kein Auto aufgenommen!");
	        }
	    }
	/*    private void zeigeAutosAn() {

	        if (autosModel.getAuto() != null) {

	            txtAnzeigeAutos.setText(
	                this.autosModel.getAuto()
	                    .gibAutoZurueck(' '));

	        } else {

	            zeigeInformationsfensterAn(
	                "Bisher wurde kein Auto aufgenommen!");
	        }
	    }*/

	    private void zeigeInformationsfensterAn(
	            String meldung) {

	        new MeldungsfensterAnzeiger(
	            AlertType.INFORMATION,
	            "Information",
	            meldung).zeigeMeldungsfensterAn();
	    }

	    @Override
	    public void update() {
	        this.zeigeAutosAn();
	    }
	}
