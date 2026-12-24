package com.usthb.library.model.singleton;

import java.util.*;
import com.usthb.library.model.composite.CatalogItem;
import com.usthb.library.model.loan.Loan;
import com.usthb.library.model.loan.Member;
import com.usthb.library.model.loan.Reservation;
import com.usthb.library.model.observer.LibraryObserver;
import com.usthb.library.model.observer.LibrarySubject;
import com.usthb.library.model.strategy.LoanPolicy;
import com.usthb.library.model.strategy.PenaltyStrategy;

public class Library implements LibrarySubject{
	
	private static volatile Library instance;

    private CatalogItem rootCatalog;
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private final List<LibraryObserver> observers = new ArrayList<>();

    private LoanPolicy loanPolicy;
    private PenaltyStrategy penaltyStrategy;

    private Library() {}

    public static Library getInstance() {
        if (instance == null) {
            synchronized (Library.class) {
                if (instance == null) {
                    instance = new Library();
                }
            }
        }
        return instance;
    }
    @Override
    public void addObserver(LibraryObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(LibraryObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String eventType, String message) {
        for (LibraryObserver observer : observers) {
            observer.onEvent(eventType, message);
        }
    }

    public CatalogItem getRootCatalog() { return rootCatalog; }
    public void setRootCatalog(CatalogItem rootCatalog) { this.rootCatalog = rootCatalog; }
    public Map<String, Member> getMembers() { return members; }
    public List<Loan> getLoans() { return loans; }
    public List<Reservation> getReservations() { return reservations; }
    public LoanPolicy getLoanPolicy() { return loanPolicy; }
    public void setLoanPolicy(LoanPolicy loanPolicy) { this.loanPolicy = loanPolicy; }
    public PenaltyStrategy getPenaltyStrategy() { return penaltyStrategy; }
    public void setPenaltyStrategy(PenaltyStrategy penaltyStrategy) { this.penaltyStrategy = penaltyStrategy; }
}

