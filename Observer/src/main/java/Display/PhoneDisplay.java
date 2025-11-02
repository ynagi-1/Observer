package Display;

import org.example.Observer;

public class PhoneDisplay implements Observer {
    private float speed;

    @Override
    public void update(float speed) {
        this.speed = speed;
        display();
    }

    private void display() {
        System.out.println("Phone Display: Car speed updated - " + speed + " km/h");
    }
}

