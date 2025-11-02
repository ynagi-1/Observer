package Display;

import org.example.Observer;

public class DashboardDisplay implements Observer {
    private float speed;

    @Override
    public void update(float speed) {
        this.speed = speed;
        display();
    }

    private void display() {
        System.out.println("Dashboard Display: Car speed updated - " + speed + " km/h");
    }
}
