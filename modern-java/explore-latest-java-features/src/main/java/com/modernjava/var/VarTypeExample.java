package com.modernjava.var;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class VarTypeExample {


    //var in the class properties are not allowed.
    //private var x = "abc";



    public static void main(String[] args) {
        var list = List.of("a", "b", "c");

        var map = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("b", 2),
                Map.entry("c", 3)
        );

        for(var name : list) {
            IO.println(name);
        }
        map.forEach((k, v) -> IO.println(k + " : " + v));
        var transformedName = transform("hello");
        IO.println("Transformed Name: " + transformedName);
        //limitattions
        //var x = null; // var cannot be initialized with null
        //var x; // var cannot be used without initialization
        //var x = 10, y = 20; // var cannot be used in multiple variable declarations
        //var x = "AV";
        //x = 10; // var cannot be used to change the type of the variable
        //var cannot be used in the method signature
        //var cannot be used in the catch block
        //var cannot be used as class properties
    }

    static String transform(String name) { // var in the function argument is not allowed

        return name.toUpperCase();

    }

}

