// Factory responsible for creating/replacing engines and cars.
public class CarFactory {
    public Car createCar(EngineType engineType, String carName) {
        return new CarBuilder()
                .withName(carName)
                .withEngine(createEngine(engineType))
                .build();
    }

    public void replaceEngine(Car car, EngineType newEngineType) {
        car.installEngine(createEngine(newEngineType));
    }

    private Engine createEngine(EngineType engineType) {
        return switch (engineType) {
            case GASOLINE -> new GasolineEngine();
            case ELECTRONIC -> new ElectronicEngine();
            case MIXED_HYBRID -> new MixedHybridEngine();
        };
    }
}
