package com.modernjava.sealed;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {
    @Test
    void testVehicle() {
        Vehicle vehicle = new Car();
        assertTrue(vehicle instanceof Vehicle);
        assertTrue(vehicle instanceof Car);
        assertFalse(vehicle instanceof Truck);
    }

    @Test
    //test start method of Car class
    void testCarStart() {
        Vehicle vehicle = new Car();
        assertEquals("Car is starting", vehicle.start());
    }
}