public interface Engine {
    void increase();

    void decrease();

    int getSpeed();

    String getEngineName();

    void syncWithCarSpeed(int carSpeed);
}
