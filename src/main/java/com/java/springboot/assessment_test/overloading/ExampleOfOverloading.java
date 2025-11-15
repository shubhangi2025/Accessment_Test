package com.java.springboot.assessment_test.overloading;

public class ExampleOfOverloading {

    public static void main(String[] args) {
            MathUtils math = new MathUtils();

            System.out.println(math.add(5, 10));          // Calls method #1
            System.out.println(math.add(5, 10, 15));      // Calls method #2
            System.out.println(math.add(2.5, 3.7));
        }

}
