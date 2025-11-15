package com.java.springboot.assessment_test.static_tutorial;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StaticBlockDemoTest {
    @Test
    public void staticBlockTest(){
        assertEquals(6, StaticBlockDemo.divisions.size());
    }
}
