package org.example;

import java.util.HashMap;
//1. HashMap: Linked list for collision handling
//Suppose two different keys get the same bucket index.
//Bucket 2 → Node(10) → Node(20) → null
//
//
//Here, the linked nodes handle collisions.
//
//If there is no collision, there is no need for a chain in that bucket.
//2. LinkedHashMap: Two linked structures
//LinkedHashMap uses:
//
//A. Bucket-level linked nodes
//
//Used for collision handling, just like HashMap.
//
//B. Doubly linked list
//
//Used to maintain insertion order, even when there are no collisions.
//- HashMap: Hashing decides the bucket. A tree may organise entries inside a heavily collided bucket.
//- TreeMap: One Red-Black Tree organises all keys according to their natural ordering or Comparator.
public class Mapmain {
    public static void main(String[] args)
    {

    }
}
