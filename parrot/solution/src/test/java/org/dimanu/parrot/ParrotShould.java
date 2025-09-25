package org.dimanu.parrot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParrotShould {

    @Test
    void calculateSpeedOfEuropeanParrot() {
        Parrot parrot = Parrot.create(ParrotType.EUROPEAN, 0, 0, false);
        assertEquals(12.0, parrot.calculateSpeed(), 0.0);
    }
    @Test
    void calculateSpeedOfAfricanParrot_With_One_Coconut() {
        Parrot parrot = Parrot.create(ParrotType.AFRICAN, 1, 0, false);
        assertEquals(3.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedOfAfricanParrot_With_Two_Coconuts() {
        Parrot parrot = Parrot.create(ParrotType.AFRICAN, 2, 0, false);
        assertEquals(0.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedOfAfricanParrot_With_No_Coconuts() {
        Parrot parrot = Parrot.create(ParrotType.AFRICAN, 0, 0, false);
        assertEquals(12.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_nailed() {
        Parrot parrot = Parrot.create(ParrotType.NORWEGIAN_BLUE, 0, 1.5, true);
        assertEquals(0.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_not_nailed() {
        Parrot parrot = Parrot.create(ParrotType.NORWEGIAN_BLUE, 0, 1.5, false);
        assertEquals(18.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void calculateSpeedNorwegianBlueParrot_not_nailed_high_voltage() {
        Parrot parrot = Parrot.create(ParrotType.NORWEGIAN_BLUE, 0, 4, false);
        assertEquals(24.0, parrot.calculateSpeed(), 0.0);
    }

    @Test
    void getCryOfEuropeanParrot() {
        Parrot parrot = Parrot.create(ParrotType.EUROPEAN, 0, 0, false);
        assertEquals("Sqoork!", parrot.getCry());
    }

    @Test
    void getCryOfAfricanParrot() {
        Parrot parrot = Parrot.create(ParrotType.AFRICAN, 1, 0, false);
        assertEquals("Sqaark!", parrot.getCry());
    }
    @Test
    void getCryOfNorwegianBlueHighVoltage() {
        Parrot parrot = Parrot.create(ParrotType.NORWEGIAN_BLUE, 0, 4, false);
        assertEquals("Bzzzzzz", parrot.getCry());
    }

    @Test
    void getCryOfNorwegianBlueNoVoltage() {
        Parrot parrot = Parrot.create(ParrotType.NORWEGIAN_BLUE, 0, 0, false);
        assertEquals("...", parrot.getCry());
    }
}