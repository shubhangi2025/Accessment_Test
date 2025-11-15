package com.java.springboot.assessment_test.exception_handling;

public class ExceptionHandlingExample4 {
    public static void main(String[] args){
        try {
            int[] numbers = {1, 2, 3};
            int index = 4; // This will cause an ArrayIndexOutOfBoundsException
            int result = numbers[index] / 0; // This line would throw an ArithmeticException if reached
            System.out.println("This line won't be executed.");
        }catch (ArithmeticException | ArrayIndexOutOfBoundsException e){ // two exception separated by
            System.out.println("Caught an Exception: " + e.getMessage());
        }catch (Exception e) {
            System.out.println("Caught a generic Exception: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}
