package com.lab6;

import org.junit.Test;

public class PersonTest_ExpectedAnnotation {

    @Test(expected = IllegalArgumentException.class)
    public void testAgeLessThanZero() {
        new Person("An", -1);
    }
}
