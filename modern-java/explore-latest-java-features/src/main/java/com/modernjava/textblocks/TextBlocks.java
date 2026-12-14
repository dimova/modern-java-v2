package com.modernjava.textblocks;

public class TextBlocks {



    public static String multiLineString() {
        //old way
        var multiLine = "This is a\n" +
                "    multiline string\n" +
                "with newlines inside";

        return  multiLine;
    }
    public static String multiLineStringV2() {
        //old way
        var multiLine = """
                This is a
                multiline string
                with newlines inside
                """;

        return  multiLine;
    }
    public static String multiLineStringV3(String name) {
        //old way
        var multiLine = """
                Hello %s
                This is a
                multiline string
                with newlines inside
                """.formatted(name);

        return  multiLine;
    }
    public static String sql(){

        return """
                SELECT *
                FROM users
                WHERE name = 'John'
                """;
    }

    public static String json(){

        return """
                {
                    "name": "John",
                    "age": 30,
                    "city": "New York"
                }
                """;
    }

    public static void main(String[] args) {

        IO.println("multiLineString = " + multiLineString());
        IO.println("multiLineStringV2 = " + multiLineStringV2());
        IO.println("multiLineStringV3 = " + multiLineStringV3("John"));
        IO.println("sql = " + sql());
        IO.println("json = " + json());
    }
}
