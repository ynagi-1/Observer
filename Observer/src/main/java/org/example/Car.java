package org.example;

import java.util.ArrayList;
import java.util.List;

class Car implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float speed = 0;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(speed);
        }
    }

    public void setSpeed(int newSpeed) {
        this.speed = newSpeed;
        notifyObservers();
    }
}

