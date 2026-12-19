package org.example;

public class NestedClass {
    static class B{
        public void staticdisplay()
        {
            System.out.println("Display static  inner class");
        }
    }
    class C{
        public void nonstaticdisplay()
        {
            System.out.println("Non_Static_display");
        }
    }
}
