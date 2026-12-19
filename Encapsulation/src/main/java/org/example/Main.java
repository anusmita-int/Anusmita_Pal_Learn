package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
      Encapsu encapsu = new Encapsu();
      encapsu.getAge();
      EncapOvveride encapOvveride = new EncapOvveride();
      System.out.println(encapOvveride.getter());
      Compile_Time_Polymorphism compileTimePolymorphism = new Compile_Time_Polymorphism();
    compileTimePolymorphism.Cal();
    System.out.println(compileTimePolymorphism.cal(99,3));
        }
    }

