class Vehicle {
    final int speedLimit = 100;

    final void display() {
        System.out.println("Speed Limit: " + speedLimit);
    }
}

public class FinalKeyword {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.display();
    }
}
