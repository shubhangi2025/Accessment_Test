package com.java.springboot.assessment_test.shallow_deep_copy;

/**
 * Creates a new object but copies references of the original object’s fields.
 * References nested objects from the original object, so changes to nested objects affect both the original and the copy.
 * It’s more memory efficient because it shares references to existing objects.
 * It’s faster since it only copies references.
 */
public class ExampleOfShallowCopy {
    public static void main(String args[]){
        int[] vals = {3, 7, 9};
        ShallowCopy shallowCopy = new ShallowCopy(vals);
        shallowCopy.showData(); // prints out [3, 7, 9]
        vals[0] = 13;
        shallowCopy.showData(); // prints out [13, 7, 9]

        // Very confusing, because we didn't
        // intentionally change anything about
        // the object shallowCopy refers to.
    }
}
