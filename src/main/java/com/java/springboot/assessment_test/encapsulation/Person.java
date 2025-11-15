package com.java.springboot.assessment_test.encapsulation;

/**
 * example to illustrate Encapsulation in java
 * Encapsulation hides data using private fields and public getters/setters.
 */
public class Person {

   // private field only can be accessible with the help of getter and setters
   private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
