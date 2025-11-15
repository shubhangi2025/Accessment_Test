package com.java.springboot.assessment_test.shallow_deep_copy;

import java.util.Arrays;

public class ShallowCopy {
    int[] values;
    public ShallowCopy(int[] values) {
        this.values = values;
    }
    public void showData() {
        System.out.println( Arrays.toString(values) );
    }
}
