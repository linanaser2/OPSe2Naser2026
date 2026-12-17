package business;

	import java.io.BufferedWriter;
	import java.io.FileWriter;
	import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
	import java.util.Set;

	import fileCreatorsNaser.ConcreateCreatorCsvTxt;
	import fileCreatorsNaser.ReaderCreatorNaser;
	import fileCreatorsNaser.ReaderProductNaser;
	import ownUtil.ObserverableVonNaser;
	import ownUtil.ObserverVonNaser;

	public class AutoModel implements ObserverableVonNaser {

	 //   private Auto auto;
		
		private ArrayList<Auto>autos=new ArrayList<>(); 
		
		
	    private Set<ObserverVonNaser> observers;
	    private static AutoModel theInstance;

	  /*  public Auto getAuto() {
	        return auto;
	    }*/
	    
	    
	    public ArrayList<Auto>getAutos(){
	    	return autos;
	    }

	    private AutoModel() {
	        observers = new HashSet<>();
	    }

	    public static AutoModel getInstance() {
	        if (theInstance == null) {
	            theInstance = new AutoModel();
	        }
	        return theInstance;
	    }

	 /*   public void setAuto(Auto auto) {
	        this.auto = auto;
	        notifyObservers();
	    }*/
	    
	    public void addAuto(Auto auto) {
	    	this.autos.add(auto); 
	    	notifyObservers(); 
	    }

	    public void leseAusDatei(String typ) throws IOException {

	        ReaderCreatorNaser creator;
	        ReaderProductNaser product;

	        creator = new ConcreateCreatorCsvTxt();

	        product = creator.factoryMethod(typ);

	        try {
	            String[] zeile = product.leseAusDatei();

	         //   this.auto = new Auto(
	            this.autos.add(new Auto (
	                zeile[0],
	                zeile[1],
	                zeile[2],
	                Float.parseFloat(zeile[3]),
	                zeile[4].split("_")));
	        } finally {
	            product.schliesseDatei();
	        }

	        notifyObservers();
	    }

	    public void schreibeAutosInCsvDatei() throws IOException {

	        BufferedWriter aus =
	            new BufferedWriter(
	                new FileWriter("AutosAusgabe.csv", true));
	        
	        for (Auto auto: this.autos) {
	        	aus.write(auto.gibAutoZurueck(';'));
	        }
	        
	        aus.close();
	    }

	    @Override
	    public void addObserver(ObserverVonNaser obs) {
	        observers.add(obs);
	    }

	    @Override
	    public void removeObserver(ObserverVonNaser obs) {
	        observers.remove(obs);
	    }

	    @Override
	    public void notifyObservers() {
	        for (ObserverVonNaser obs : observers) {
	            obs.update();
	        }
	    }
	}