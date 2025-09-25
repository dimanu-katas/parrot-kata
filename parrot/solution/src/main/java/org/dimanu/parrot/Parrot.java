package org.dimanu.parrot;

public abstract class Parrot {

    protected static final double BASE_SPEED = 12.0;

    public static Parrot createParrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        if (type == ParrotType.EUROPEAN){
            return new EuropeanParrot();
        }
        if (type == ParrotType.AFRICAN){
            return new AfricanParrot(numberOfCoconuts);
        }
        if (type == ParrotType.NORWEGIAN_BLUE){
            return new NorwegianBlueParrot(voltage, isNailed);
        }
        throw new IllegalArgumentException("Unknown parrot type: " + type);
    }

    public abstract double getSpeed();

    public abstract String getCry();
}