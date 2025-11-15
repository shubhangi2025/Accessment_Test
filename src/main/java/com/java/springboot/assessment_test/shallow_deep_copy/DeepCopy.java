package com.java.springboot.assessment_test.shallow_deep_copy;

import java.util.Arrays;

public class DeepCopy {
    int[] values;
    public DeepCopy(int[] values) {
        this.values = new int[values.length];
        for (int i=0; i< values.length; i++){
            this.values[i] = values[i];
        }
    }
    public void showData() {
        System.out.println(Arrays.toString(values));
    }
}
