public class MixedHybridEngine implements Engine {
    private final GasolineEngine gasolineEngine = new GasolineEngine();
    private final ElectronicEngine electronicEngine = new ElectronicEngine();
    private Engine activeEngine = electronicEngine;

    @Override
    public void increase() {
        activeEngine.increase();
    }

    @Override
    public void decrease() {
        activeEngine.decrease();
    }

    @Override
    public int getSpeed() {
        return activeEngine.getSpeed();
    }

    @Override
    public String getEngineName() {
        return "MixedHybridEngine(active=" + activeEngine.getEngineName() + ")";
    }

    @Override
    public void syncWithCarSpeed(int carSpeed) {
        Engine requiredEngine = carSpeed < 50 ? electronicEngine : gasolineEngine;

        if (requiredEngine != activeEngine) {
            while (activeEngine.getSpeed() > 0) {
                activeEngine.decrease();
            }
            activeEngine = requiredEngine;
        }

        Engine inactiveEngine = activeEngine == electronicEngine ? gasolineEngine : electronicEngine;
        while (inactiveEngine.getSpeed() > 0) {
            inactiveEngine.decrease();
        }

        while (activeEngine.getSpeed() < carSpeed) {
            activeEngine.increase();
        }
        while (activeEngine.getSpeed() > carSpeed) {
            activeEngine.decrease();
        }
    }
}
