package com.lab6;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;

import static org.hamcrest.CoreMatchers.equalTo;

public class ErrorCollectorExample {

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    @Test
    public void testCollectErrors() {
        // Cố tình viết sai để thấy gom nhiều lỗi
        collector.checkThat(2 + 2, equalTo(5));
        collector.checkThat("JUnit", equalTo("TestNG"));
        collector.checkThat(10 / 2, equalTo(6));
    }
}
