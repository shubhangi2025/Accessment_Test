package com.java.springboot.assessment_test.overloading;

import org.springframework.stereotype.Service;

@Service
class MathUtils {

    // Overloaded method #1 – adds two integers
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method #2 – adds three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method #3 – adds two doubles
    double add(double a, double b) {
        return a + b;
    }
}
