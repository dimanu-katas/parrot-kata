package org.dimanu.parrot;

public class AfricanParrot extends Parrot {

    public static final double LOAD_FACTOR = 9.0;
    protected static final double BASE_SPEED = 12.0;
    public static final int MIN_SPEED = 0;

    private final int numberOfCoconuts;

    public AfricanParrot(int numberOfCoconuts) {
        this.numberOfCoconuts = numberOfCoconuts;
    }

    @Override
    public double calculateSpeed() {
        return Math.max(MIN_SPEED, BASE_SPEED - LOAD_FACTOR * numberOfCoconuts);
    }

    @Override
    public String getCry() {
        return "Sqaark!";
    }
}
