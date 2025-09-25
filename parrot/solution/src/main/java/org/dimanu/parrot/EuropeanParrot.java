package org.dimanu.parrot;

public class EuropeanParrot extends Parrot {

    private static final double BASE_SPEED = 12.0;

    @Override
    public double calculateSpeed() {
        return BASE_SPEED;
    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }
}
