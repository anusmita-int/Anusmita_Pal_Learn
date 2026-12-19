package org.example;

import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class AgeException {
    public static void main(String[] args)
    {
        try{
            FileReader fr = new FileReader(
                    "C:/Users/AnusmitaPal/Downloads/Git_Document.txt"
            );
        }
        catch (IOException e)
        {
            System.out.println(e.toString());
            System.out.println(Arrays.toString(e.getStackTrace()));
            System.out.println(e.getMessage());
            System.out.println(e.getLocalizedMessage());
            System.out.println(e.getClass());
            System.out.println(e.getCause());

        }
    }
}