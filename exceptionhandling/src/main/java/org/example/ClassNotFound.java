package org.example;

import static java.lang.Class.forName;

public class ClassNotFound {
    public static void main(String[] args) throws ClassNotFoundException
    {
        Class.forName("org.example.Student");

    }
}
