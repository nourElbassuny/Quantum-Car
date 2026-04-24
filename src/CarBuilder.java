public class CarBuilder {
    private String name = "Car";
    private Engine engine;

    public CarBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public CarBuilder withEngine(Engine engine) {
        this.engine = engine;
        return this;
    }

    public Car build() {
        return new Car(name, engine);
    }
}
