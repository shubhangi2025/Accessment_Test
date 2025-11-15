package com.java.springboot.assessment_test.math;

/**
 * example to print even numbers from 1 to 50
 */
public class Evens {
    public static void main(String[] args){
        print1to50EvenNumbers();
    }

    private static void print1to50EvenNumbers() {
        System.out.println("1 to 50 even numbers:");
        for (int i= 1; i<=50; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
        }
    }
}
