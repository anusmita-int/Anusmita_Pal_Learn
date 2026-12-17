package org.example;

public class Singelton {
    private static Singelton obj;
    int id;
    private Singelton(int id)
    {
      this.id=id;
    }
    public Singelton getInstance()
    {
        if(obj == null)
        {
            obj = new Singelton(10);
        }

        return obj;
    }
    System.out.println(id)


}
