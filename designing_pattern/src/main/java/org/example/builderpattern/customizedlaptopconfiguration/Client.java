package org.example.builderpattern.customizedlaptopconfiguration;

public class Client {
    public static  void  main(String[] args)
    {
        Customizedlaptop customizedlaptop =new Customizedlaptop.Builder().ram(32).processor(45).storage(22).operatingSystem("Mac").Build();
        String res = customizedlaptop.toString();
        System.out.println(res);
    }
}
