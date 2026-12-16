package org.example;

public class EX {

    public static void main(String[] args) throws CustomExcep {

            int a= 90;
            if(a>10)
            {


                    Throwable e = new Throwable();
                    throw new CustomExcep("Invalid",e);


            }


    }
}
