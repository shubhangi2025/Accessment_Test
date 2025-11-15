package com.java.springboot.assessment_test.math;

public class Test {
    public static void main(String[] args) {
        int x = 5;
        x += (x++ * 2);
        System.out.println(x);
    }
}