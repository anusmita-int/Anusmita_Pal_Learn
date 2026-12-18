package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
       NestedClass.B staticnestedclass = new NestedClass.B();
          staticnestedclass.staticdisplay();
          NestedClass nestedClass=new NestedClass();
          NestedClass.B nonstaticnestedclass = new NestedClass.B();
          nonstaticnestedclass.staticdisplay();
          LocalInnerClass localInnerClass= new LocalInnerClass();
          localInnerClass.verifyCustomer();
          int cal = Utility.cal(4,5);
          System.out.println(cal);
         Singelton oneobject =Singelton.getInstance();
         System.out.println(oneobject.id);
        Eenum sucess = Eenum.SUCESS;
        /// ///After Enum Initialization

    }

    }

