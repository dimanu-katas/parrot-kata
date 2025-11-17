package org.dimanu.parrot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParrotShould {

    @Test
    void calculateSpeedOfEuropeanParrot() {
        Parrot parrot = Parrot.european();
        assertEquals(12.0, parrot.calculateSpeed(), 0.0);
    }
    @Test
    void calculateSpeedOfAfricanParrot_With_One_Coconut() {
        Parrot parrot = Parrot.african(1);
        assertEquals(3.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedOfAfricanParrot_With_Two_Coconuts() {
        Parrot parrot = Parrot.african(2);
        assertEquals(0.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedOfAfricanParrot_With_No_Coconuts() {
        Parrot parrot = Parrot.african(0);
        assertEquals(12.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_nailed() {
        Parrot parrot = Parrot.norwegianBlue(1.5, true);
        assertEquals(0.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_not_nailed() {
        Parrot parrot = Parrot.norwegianBlue(1.5, false);
        assertEquals(18.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_not_nailed_high_voltage() {
        Parrot parrot = Parrot.norwegianBlue(4, false);
        assertEquals(24.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void getCryOfEuropeanParrot() {
        Parrot parrot = Parrot.european();
        assertEquals("Sqoork!", parrot.cry());
    }

    @Test
    void getCryOfAfricanParrot() {
        Parrot parrot = Parrot.african(1);
        assertEquals("Sqaark!", parrot.cry());
    }
    @Test
    void getCryOfNorwegianBlueHighVoltage() {
        Parrot parrot = Parrot.norwegianBlue(4, false);
        assertEquals("Bzzzzzz", parrot.cry());
    }

    @Test
    void getCryOfNorwegianBlueNoVoltage() {
        Parrot parrot = Parrot.norwegianBlue(0, false);
        assertEquals("...", parrot.cry());
    }
}