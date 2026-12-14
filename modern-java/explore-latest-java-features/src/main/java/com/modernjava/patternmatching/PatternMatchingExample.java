package com.modernjava.patternmatching;

public class PatternMatchingExample {

    //old way of doing pattern matching
    public String pattern(Object o) {
        if (o instanceof Integer) {
            var i = (Integer) o;
            return "Integer:" + i;
        }
        if (o instanceof String) {
            var i = (String) o;
            return "String of length:" + i.length();
        }
        return "Not a String or Integer";

    }
    //new way of doing pattern matching using latest Java features, Java 16
    public String patternMatchingUsingInstanceOf(Object o) {
        if (o instanceof Integer i) {
            return "Integer:" + i;
        }
        if (o instanceof String s) {
            return "String of length:" + s.length();
        }
        return "Not a String or Integer";
    }
    //Java 21 introduced pattern matching for switch expressions and statements. This feature allows developers to use patterns in switch cases, making it easier to work with different types of data.
    public String patternMatchingUsingSwitch(Object o) {
        return switch (o) {
            case null -> "Not a String or Integer";
            case Integer i -> "Integer:" + i;
            case String s -> "String of length:" + s.length();
            default -> "Not a String or Integer";
        };
    }


}
