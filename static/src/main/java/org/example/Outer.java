package org.example;
//A static nested class can be extended by another class in Java.
public class Outer {
    static class A{
        public void display()
        {
            System.out.println("Displayyyy");
        }
    }
    public class B extends Outer.A{
        void show()
        {
            System.out.println("Show");
        }
    }
}
