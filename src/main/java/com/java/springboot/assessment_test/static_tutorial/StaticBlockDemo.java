package com.java.springboot.assessment_test.static_tutorial;

import java.util.ArrayList;
import java.util.List;

public class StaticBlockDemo {
    public static List<String> divisions = new ArrayList<>();

    static{
        divisions.add("5a");
        divisions.add("5b");
        divisions.add("5c");
    }
    static{
        divisions.add("5d");
        divisions.add("5e");
        divisions.add("5f");
    }
}
