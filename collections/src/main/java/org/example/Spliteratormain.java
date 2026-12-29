package org.example;

import java.util.Spliterator;
import java.util.function.Consumer;

public class Spliteratormain {
    Spliterator<Integer> sp=new Spliterator<Integer>() {
        @Override
        public boolean tryAdvance(Consumer<? super Integer> action) {
            return false;
        }

        @Override
        public Spliterator<Integer> trySplit() {
            return null;
        }

        @Override
        public long estimateSize() {
            return 0;
        }

        @Override
        public int characteristics() {
            return 0;
        }
    };


}
