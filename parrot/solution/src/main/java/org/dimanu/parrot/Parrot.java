package org.dimanu.parrot;

public abstract class Parrot {

    protected static final double BASE_SPEED = 12.0;

    protected final double voltage;
    protected final boolean isNailed;

    public Parrot(double voltage, boolean isNailed) {
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    public static Parrot createParrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        if (type == ParrotType.EUROPEAN){
            return new EuropeanParrot(voltage, isNailed);
        }
        if (type == ParrotType.AFRICAN){
            return new AfricanParrot(numberOfCoconuts, voltage, isNailed);
        }
        if (type == ParrotType.NORWEGIAN_BLUE){
            return new NorwegianBlueParrot(voltage, isNailed);
        }
        throw new IllegalArgumentException("Unknown parrot type: " + type);
    }

    public abstract double getSpeed();

    public abstract String getCry();
}