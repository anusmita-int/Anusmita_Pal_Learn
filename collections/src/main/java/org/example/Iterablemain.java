package org.example;

import java.util.Iterator;
import java.util.function.Consumer;

/// iteratable is a functional interface it has one abstract method which is iterable()
public class Iterablemain {
    public static void main(String[] args) {
        Iterable<String> it = new Iterable() {
            @Override
            public Iterator iterator() {
                return null;
            }
        };
        Consumer<String> c = (o) -> System.out.println("OBJECT here");
        ///c.accept("anusmita");
        ///  iterator has another defeault method forEach eherere consumer interface is taking as a parameneter
    }
}
