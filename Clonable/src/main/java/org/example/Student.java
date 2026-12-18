package org.example;

public class Student implements Cloneable{
    String id;
    String name;
    Student(String id,String name)
    {
        this.id=id;
        this.name=name;
    }
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}
