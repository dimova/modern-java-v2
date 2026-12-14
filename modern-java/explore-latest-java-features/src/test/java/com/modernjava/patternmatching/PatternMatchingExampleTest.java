package com.modernjava.patternmatching;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PatternMatchingExampleTest {

    private final PatternMatchingExample patternMatchingExample = new PatternMatchingExample();

    @ParameterizedTest
    @MethodSource("input")
    void pattern(Object value, String expectedResult) {
        assertEquals(expectedResult, patternMatchingExample.pattern(value));
    }

    @ParameterizedTest
    @MethodSource("input")
    void patternMatchingUsingInstanceOf(Object value, String expectedResult) {
        assertEquals(expectedResult, patternMatchingExample.patternMatchingUsingInstanceOf(value));
    }

    @ParameterizedTest
    @MethodSource("input")
    void patternMatchingUsingSwitch(Object value, String expectedResult) {
        assertEquals(expectedResult, patternMatchingExample.patternMatchingUsingSwitch(value));
    }

    private static Stream<Arguments> input() {
        return Stream.of(
                Arguments.of("Dilip", "String of length:5"),
                Arguments.of(1, "Integer:1"),
                Arguments.of(null, "Not a String or Integer"),
                Arguments.of(3.14, "Not a String or Integer"),
                Arguments.of(true, "Not a String or Integer")
        );
    }

}