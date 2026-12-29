package org.example;

import java.util.*;

public class list {
/*Why is ArrayList faster than LinkedList when accessing elements?

Answer:

ArrayList uses indexes to directly access elements in an array, so accessing an element takes O(1).

LinkedList must traverse nodes one by one from the beginning or end to reach the required index, so accessing an element takes O(n).*/
public static void main()
{
    List<Integer> arraylist = new ArrayList<>();
    List<Integer>linkedlist=new LinkedList<>();
    arraylist.add(80);
    arraylist.add(20);
    arraylist.add(30);
    arraylist.addFirst(7);
    linkedlist.add(1);
    linkedlist.add(2);
    linkedlist.add(3);
    linkedlist.add(4);
    linkedlist.remove(0);
    linkedlist.replaceAll(n->n%2);
    System.out.println(linkedlist);
    linkedlist.remove(0);
    System.out.println(linkedlist);
    linkedlist.addFirst(22);
    linkedlist.addLast(66);
    System.out.println(linkedlist.contains(66));
    System.out.println(linkedlist);
    arraylist.stream().forEach(x->System.out.println(x));
    System.out.println(arraylist.size());
    System.out.println(arraylist.set(1,2));
    //Collections.sort(arraylist);
    arraylist.sort((a,b)->a-b);
    List<Student>studentlist=new ArrayList<>();
    studentlist.add(new Student(23,"anusmita"));
    System.out.println(studentlist);
    System.out.println(arraylist);
  ArrayList<Integer>arr=new ArrayList<>();
    List<Integer>immutablelist = List.of(1,2,3);
    System.out.println(immutablelist);
    //immutablelist.add(8);
    System.out.println(immutablelist);
  List<Integer>stack = new Stack<>();
  stack.add(8);
  stack.add(7);
  stack.add(765);
  List<Integer>l=new ArrayList<>(10);
  //List<Integer>linkedlist= new LinkedList<>(10);LinkedList does not have an initial capacity parameter in Java.
  //stack.pop(); not  work because ovveride function  only and parent reference function
}
}
/*Constructor	Meaning
new ArrayList<>()	Creates an empty list
new ArrayList<>(10)	Creates a list with initial capacity 10
new ArrayList<>(collection)	Creates a list containing elements from another collection*/
/*Constructor	Meaning
new LinkedList<>()	Creates an empty linked list
new LinkedList<>(collection)	Creates a linked list containing elements from another collection*/
/*Arrays.asList() is a static method of the Arrays utility class that converts an array or multiple values into a fixed-size List.*/
/*
new ArrayList<>(List.of(1, 2, 3))
1. List.of(1, 2, 3) creates an immutable list.
2. new ArrayList<>(...) calls the ArrayList constructor that accepts a Collection.
3. The constructor copies the elements into a new ArrayList.
4. The new ArrayList is mutable.
 */
//Correct. of() is a static method in the List interface.
//Method	Works with	Purpose
//Collections.reverse(list)	List	Reverse existing elements
//Collections.reverseOrder()	Returns Comparator	Reverse natural ordering
//Collections.sort(list)	Sorts a list in natural order
//Method	Argument	Purpose
//Collections.reverse(list)	List	Reverse existing order
//Collections.reverseOrder()	No argument	Returns reverse Comparator
//Collections.sort(list)	List	Natural-order sorting
//Collections.sort(list, comparator)	List + Comparator	Custom-order sorting
