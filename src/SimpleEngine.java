public abstract class SimpleEngine implements Engine {
    private int speed;

    @Override
    public void increase() {
        if (speed < 200)
            speed++;
        else {
            System.out.println("This is the maximum speed of engine");
        }
    }

    @Override
    public void decrease() {
        if (speed > 0) {
            speed--;
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void syncWithCarSpeed(int carSpeed) {
        while (speed < carSpeed) {
            increase();
        }
        while (speed > carSpeed) {
            decrease();
        }
    }
}
