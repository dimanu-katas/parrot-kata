package org.dimanu.parrot;

public abstract class Parrot {

    public static Parrot european() {
        return new EuropeanParrot();
    }

    public static Parrot african(int numberOfCoconuts) {
        return new AfricanParrot(numberOfCoconuts);
    }

    public static Parrot norwegianBlue(double voltage, boolean isNailed) {
        return new NorwegianBlueParrot(voltage, isNailed);
    }

    public abstract double calculateSpeed();

    public abstract String cry();
}