package org.dimanu.parrot;

public class AfricanParrot extends Parrot {

    public static final double LOAD_FACTOR = 9.0;

    public AfricanParrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        super(ParrotType.AFRICAN, numberOfCoconuts, voltage, isNailed);
    }

    @Override
    public double getSpeed() {
        return Math.max(0, BASE_SPEED - LOAD_FACTOR * numberOfCoconuts);
    }

    @Override
    public String getCry() {
        return switch (type) {
            case EUROPEAN -> "Sqoork!";
            case AFRICAN -> "Sqaark!";
            case NORWEGIAN_BLUE -> voltage > 0 ? "Bzzzzzz" : "...";
        };
    }
}
