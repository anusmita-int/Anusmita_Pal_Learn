package org.example;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.*;
import java.util.concurrent.DelayQueue;

public class Queuemain {
    public static void main(String[] args)
    {
        List<Integer>list= new ArrayList<>(10);
        list.add(3);
        list.add(5);
        list.add(6);
        Queue<Integer>queue = new LinkedList<>(list);
        Queue<Integer>queue1= new ArrayDeque<>(list);
        System.out.println(queue1);
        //ArrayDeque has an initial capacity parameter.
        Queue<Integer>pq= new PriorityQueue<>((a,b)->b-a);
        pq.add(2);
        pq.add(1);
        pq.add(3);
        System.out.println(pq);

    }
}
