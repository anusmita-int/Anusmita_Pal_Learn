package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class list {

public static void main()
{
    List<Integer> arraylist = new ArrayList<>();

    arraylist.add(80);
    arraylist.add(20);
    arraylist.add(30);
    arraylist.stream().forEach(x->System.out.println(x));
    System.out.println(arraylist.size());
    System.out.println(arraylist.set(1,2));
    //Collections.sort(arraylist);
    arraylist.sort((a,b)->a-b);
    System.out.println(arraylist);
}
}
