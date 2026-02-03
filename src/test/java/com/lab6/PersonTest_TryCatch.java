package com.lab6;

import static org.junit.Assert.fail;
import org.junit.Test;

public class PersonTest_TryCatch {

    @Test
    public void testAgeLessThanZeroTryCatch() {
        try {
            new Person("An", -2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // PASS
        }
    }
}
