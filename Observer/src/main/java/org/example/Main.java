package org.example;

import Display.DashboardDisplay;
import Display.PhoneDisplay;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();

        Observer phoneDisplay = new PhoneDisplay();
        Observer dashboardDisplay = new DashboardDisplay();


        car.addObserver(phoneDisplay);
        car.addObserver(dashboardDisplay);


        car.setSpeed(60);
        car.setSpeed(90);
        car.setSpeed(120);

        car.removeObserver(dashboardDisplay);
        car.setSpeed(80);
    }
}
