package com.java.springboot.assessment_test.compare_objects;

/**
 * example to illustrate difference between == and .equals when comparing objects
 * '==' compares references, '.equals()' compares values.
 */
public class CompareObjects {
    public static void main(String[] args){
        compareStringObjects();
    }

    private static void compareStringObjects() {
        String a = new String("hello");
        String b = "hello";
        System.out.println("a==b :" + a==b); // false
        System.out.println("a.equals(b)" + a.equals(b)); // true
    }
}
