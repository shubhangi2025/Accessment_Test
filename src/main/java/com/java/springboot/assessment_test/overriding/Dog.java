package com.java.springboot.assessment_test.overriding;

/**
 * Example of overloading and overriding
 * Overloading = same method, different parameters.
 * Overriding = subclass redefines parent method.
 */
public class Dog extends Animal{
    public static void main(String[] args){
        Animal myAnimal = new Animal();  // Animal reference and object
        Animal myDog = new Dog();        // Animal reference but Dog object

        myAnimal.makeSound();  // Calls Animal's version
        myDog.makeSound();     // Calls Dog's overridden version
    }

    protected void makeSound(){
        System.out.println("Dog barks...");
    }

}
