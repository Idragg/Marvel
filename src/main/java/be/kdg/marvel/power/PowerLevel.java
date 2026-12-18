package be.kdg.marvel.power;

public class PowerLevel {
    private int value;

    public PowerLevel(int value) {
        this.value = value;
    }

    public void add(PowerLevel other) {
        this.value += other.getValue();
    }

    public void subtract(PowerLevel other) {
        this.value -= other.getValue();
    }

    public int getValue() {
        return this.value;
    }
}
