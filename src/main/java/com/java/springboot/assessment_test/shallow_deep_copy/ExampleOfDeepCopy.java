package com.java.springboot.assessment_test.shallow_deep_copy;

/**
 * Creates a new object and recursively copies all fields, including nested objects.
 * Copies nested objects completely, so changes in one object don’t affect the other.
 * It consumes more memory because it duplicates all objects and their nested objects.
 * It’s slower as it needs to copy all nested structures recursively
 */
public class ExampleOfDeepCopy {
    public static void main(String[] args) {
        int[] vals = {3, 7, 9};
        DeepCopy deepCopy = new DeepCopy(vals);
        deepCopy.showData(); // prints out [3, 7, 9]
        vals[0] = 13;
        deepCopy.showData(); // prints out [3, 7, 9]

        // changes in vals array values will not be
        // shown in deepCopy values.
    }
}
