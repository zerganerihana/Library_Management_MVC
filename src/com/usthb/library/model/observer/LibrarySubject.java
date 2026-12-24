package com.usthb.library.model.observer;

public interface LibrarySubject {
	void addObserver(LibraryObserver observer);
    void removeObserver(LibraryObserver observer);
    void notifyObservers(String eventType, String message);

}
