package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarTest {

    @Test
    public void accelerate_NormalSpeedChange_SpeedIncreased() {

        // Arrange (include all things to do test)
        Car wardahCar = new Car( "Mazda", "Miata");
        int speedChange = 15;
        int expectedSpeed = 15;


        // Act
        wardahCar.accelerate(speedChange);


        // Assert
        int actualSpeed = wardahCar.getSpeed();
        assertEquals(expectedSpeed,actualSpeed);
    }

}