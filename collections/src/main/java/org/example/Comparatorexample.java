package org.example;

import java.util.Comparator;
//Yes! Exactly. Both String and Integer implement the Comparable interface provided by Java.
public class Comparatorexample {
   public static void main(String[] args) {
        /*Comparator<Student> comparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Integer.compare(o1.marks, o2.marks);
            }
        };*/
        Comparator<Student>comparator = new Comparator<Student>()
        {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.name.compareTo(o2.name);
            }


        };
       Student s1=new Student(40,"anusmita");
       Student s2=new Student(90,"subhomoy");
        System.out.println(comparator.compare(s1,s2));
        /*Student s1=new Student(40);
        Student s2=new Student(90);
        System.out.println(comparator.compare(s1,s2));*/
    }
}
