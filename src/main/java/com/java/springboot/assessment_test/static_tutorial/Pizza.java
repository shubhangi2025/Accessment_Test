package com.java.springboot.assessment_test.static_tutorial;

/**
 * example of static inner nested class
 * static nested class doesn’t have access to any instance members of the enclosing outer class.
 * It can only access them through an object’s reference
 */
public class Pizza {

    private static String cookedCount;
    private boolean isThinCrust;

    public static class PizzaSalesCounter {

        private static String orderedCount;
        public static String deliveredCount;

        PizzaSalesCounter() {
            System.out.println("Static field of enclosing class is "
                    + Pizza.cookedCount);
            System.out.println("Non-static field of enclosing class is "
                    + new Pizza().isThinCrust);
        }
    }

    Pizza() {
        System.out.println("Non private static field of static class is "
                + PizzaSalesCounter.deliveredCount);
        System.out.println("Private static field of static class is "
                + PizzaSalesCounter.orderedCount);
    }

    public static void main(String[] a) {
        new Pizza.PizzaSalesCounter();
    }
}
