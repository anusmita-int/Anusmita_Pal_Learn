package org.example;

public class Nonstatic {
    public static void main(String[] args) {
        NonnestedClass nc = new NonnestedClass();
        NonnestedClass.Inner inner = nc.new Inner();
        inner.fahhh();
    }
}
