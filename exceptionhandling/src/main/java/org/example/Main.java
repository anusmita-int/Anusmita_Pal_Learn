package org.example;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException{
        FileReader fr = new FileReader(
                "C:/Users/AnusmitaPal/Downloads/Git_Document.txt"
        );
        int data;
        while (fr.read()!=-1)
        {
            data= fr.read();
            System.out.print((char)data);
        }

    }/////when  I am writing a function like fr.read() it is IOEXCEPTION BUT FILENOTFOUNDEXCEPTION
} ///PARENTCLASS EXCEPTION CAN HANDLE CHILDCLASS EXCEPTION
