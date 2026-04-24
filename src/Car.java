public class Car {
    private final String name;
    private Engine installedEngine;
    private int speed;
    private boolean started;

    public Car(String name, Engine installedEngine) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Car name is required.");
        }
        if (installedEngine == null) {
            throw new IllegalArgumentException("Engine is required.");
        }
        this.name = name;
        this.installedEngine = installedEngine;
    }

    public void installEngine(Engine newEngine) {
        if (newEngine == null) {
            throw new IllegalArgumentException("Engine is required.");
        }

        installedEngine.syncWithCarSpeed(0);
        installedEngine = newEngine;
        installedEngine.syncWithCarSpeed(speed);

        System.out.println(name + " engine replaced with " + installedEngine.getEngineName());
        printState();
    }

    public void start() {
        started = true;
        speed = 0;
        installedEngine.syncWithCarSpeed(speed);

        System.out.println(name + " started.");
        printState();
    }

    public void stop() {
        while (speed > 0) {
            brake();
        }
        installedEngine.syncWithCarSpeed(0);
        started = false;

        System.out.println(name + " stopped.");
        printState();
    }

    public void accelerate() {
        if (!started) {
            System.out.println(name + " is not started. Starting automatically.");
            start();
        }

        if (speed >= 200) {
            System.out.println(name + " is already at maximum speed.");
            printState();
            return;
        }

        speed = Math.min(200, speed + 20);
        installedEngine.syncWithCarSpeed(speed);

        System.out.println(name + " accelerated.");
        printState();
    }

    public void brake() {
        if (!started) {
            System.out.println(name + " is not started.");
            printState();
            return;
        }

        if (speed <= 0) {
            System.out.println(name + " is already at minimum speed.");
            printState();
            return;
        }

        speed = Math.max(0, speed - 20);
        installedEngine.syncWithCarSpeed(speed);

        System.out.println(name + " braked.");
        printState();
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public String getInstalledEngineName() {
        return installedEngine.getEngineName();
    }

    private void printState() {
        System.out.println(
                "Car speed: " + speed +
                        " km/h, Engine speed: " + installedEngine.getSpeed() +
                        " km/h, Engine: " + installedEngine.getEngineName()
        );
    }
}
