package com.java.springboot.assessment_test.static_tutorial;

/**
 * Example of static inner class
 * Static nested classes behave exactly like any other top-level class –
 * but are enclosed in the only class that will access it, to provide better packaging convenience.
 */
public class Singleton  {
    private Singleton() {}

    private static class SingletonHolder {
        public static final Singleton instance = new Singleton();
    }

    public static Singleton getInstance() {
        return SingletonHolder.instance;
    }
}
