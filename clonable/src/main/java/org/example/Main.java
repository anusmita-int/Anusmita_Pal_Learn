package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws CloneNotSupportedException {
    Student student=new Student("123","Anusmita");
      Student s2=(Student)student.clone();
      System.out.println(student.id);
      System.out.println(s2.id);
        System.out.println(student== s2);
        System.out.println(student.equals(s2));
    }
}