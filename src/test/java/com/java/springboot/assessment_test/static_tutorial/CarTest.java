package com.java.springboot.assessment_test.static_tutorial;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CarTest {
    @Test
    public void whenNumberOfCarObjectsInitialized_thenStaticCounterIncreases(){
        new Car("Jaguar", "V8");
        new Car("Bugatti", "W16");
        Assertions.assertEquals(2, Car.numberOfCars);
    }

    @Test
    public void setNumberOfCarsStaticMethodTest(){
        Car car1 = new Car("Jaguar", "V8");
        Car car2 = new Car("Bugatti", "W16");
        Car.setNumberOfCars(4);// calling static method
        Assertions.assertEquals(4, Car.numberOfCars);//numberOfCars belogs to class not an object
        Assertions.assertEquals(4, car2.numberOfCars);// All objects see the change to the static field
    }
}
