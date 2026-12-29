package org.example;

import java.util.*;

///  iterator is not functional it has hasnext  next both abstract
public class Iteratormain {
    public static void main(String[] args)
    {
        Iterator<String> it = new Iterator<>()
        {


            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public String next() {
                return "";
            }
        };

        String[] arr = {"Java", "Python", "C++"};

        List<String> list = new ArrayList<>(Arrays.asList(arr));
        Iterator<String> it1 = list.iterator();
        /*while (it1.hasNext())
        {
              System.out.println(it1.next());
        }*/
        String i=it1.next();
        //list.forEach(n->System.out.println(n));
        Spliterator<String> spliterator = list.spliterator();
        System.out.println(spliterator.tryAdvance(n->System.out.println(n+"hh")));
       // System.out.println(spliterator.trySplit());
        spliterator.forEachRemaining(n->System.out.println(n));


    }
}
