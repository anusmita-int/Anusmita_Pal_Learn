package org.example;

public class LocalInnerClass {
    void verifyCustomer()
    {
         class Verify{//We cannot give any access specifier here
             void check() {
                 System.out.println("Verified");
             }

         }
         Verify verify = new Verify();
         verify.check();

    }
}
