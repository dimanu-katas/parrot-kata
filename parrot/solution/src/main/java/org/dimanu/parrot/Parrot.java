package org.dimanu.parrot;

public abstract class Parrot {

    public static Parrot create(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        return switch (type) {
            case EUROPEAN -> new EuropeanParrot();
            case AFRICAN -> new AfricanParrot(numberOfCoconuts);
            case NORWEGIAN_BLUE -> new NorwegianBlueParrot(voltage, isNailed);
            case null -> throw new IllegalArgumentException("Unknown parrot type: " + type);
        };
    }

    public abstract double calculateSpeed();

    public abstract String getCry();
}