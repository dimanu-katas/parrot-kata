package org.dimanu.parrot;

public abstract class Parrot {

    protected static final double BASE_SPEED = 12.0;

    protected final ParrotType type;
    protected final int numberOfCoconuts;
    protected final double voltage;
    protected final boolean isNailed;

    public Parrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        this.type = type;
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    public static Parrot createParrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        if (type == ParrotType.EUROPEAN){
            return new EuropeanParrot(numberOfCoconuts, voltage, isNailed);
        }
        if (type == ParrotType.AFRICAN){
            return new AfricanParrot(numberOfCoconuts, voltage, isNailed);
        }
        if (type == ParrotType.NORWEGIAN_BLUE){
            return new NorwegianBlueParrot(numberOfCoconuts, voltage, isNailed);
        }
        throw new IllegalArgumentException("Unknown parrot type: " + type);
    }

    public abstract double getSpeed();

    public String getCry() {
        return switch (type) {
            case EUROPEAN -> "Sqoork!";
            case AFRICAN -> "Sqaark!";
            case NORWEGIAN_BLUE -> voltage > 0 ? "Bzzzzzz" : "...";
        };
    }
}