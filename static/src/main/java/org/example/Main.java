package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
          Outer outer = new Outer();
          Outer.B b= outer.new B();
          b.display();
        }

}
