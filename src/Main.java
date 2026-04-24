public class Main {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();

        Car gasolineCar = carFactory.createCar(EngineType.GASOLINE, "Gasoline Car");
        runScenario(gasolineCar);

        Car electronicCar = carFactory.createCar(EngineType.ELECTRONIC, "Electronic Car");
        runScenario(electronicCar);

        Car hybridCar = carFactory.createCar(EngineType.MIXED_HYBRID, "Hybrid Car");
        runHybridScenario(hybridCar);

        System.out.println("\n--- Replacing engine for existing car ---");
        carFactory.replaceEngine(gasolineCar, EngineType.MIXED_HYBRID);
        runHybridScenario(gasolineCar);
    }

    private static void runScenario(Car car) {
        System.out.println("\n--- " + car.getName() + " using " + car.getInstalledEngineName() + " ---");
        car.start();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.stop();
    }

    private static void runHybridScenario(Car car) {
        System.out.println("\n--- " + car.getName() + " using " + car.getInstalledEngineName() + " ---");
        car.start();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.brake();
        car.stop();
    }
}
