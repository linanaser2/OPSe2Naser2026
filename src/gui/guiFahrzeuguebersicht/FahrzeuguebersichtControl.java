package gui.guiFahrzeuguebersicht;
import business.AutoModel;
import javafx.stage.Stage;




public class FahrzeuguebersichtControl {

    private FahrzeuguebersichtView fahrzeuguebersichtView;

    private AutoModel autosModel;

    public FahrzeuguebersichtControl(Stage primaryStage) {

        this.autosModel = AutoModel.getInstance();

        this.fahrzeuguebersichtView =
            new FahrzeuguebersichtView(
                this, primaryStage, autosModel);
    }
}