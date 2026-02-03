package com.lab6;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class PersonTest_ExpectedRule {

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    @Test
    public void testAgeLessThanZeroWithMessage() {
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage("Age must be >= 0");

        new Person("An", -5);
    }
}
