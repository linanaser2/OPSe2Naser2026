package ownUtil;

	public interface ObserverableVonNaser{

	    public void addObserver(ObserverVonNaser obs);

	    public void removeObserver(ObserverVonNaser obs);

	    public void notifyObservers();
	}