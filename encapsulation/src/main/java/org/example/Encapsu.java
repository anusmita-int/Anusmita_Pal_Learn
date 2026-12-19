package org.example;
/// / Without private variable
///
public class Encapsu {
   int age;
   private int power;
   public void setAge()
   {
      if(age>10)
      {
          this.age=age;
      }
   }
   public int getAge()
   {
       return age;
   }
   public int getter()
   {
       return power;
   }
   public void setter(int power)
   {
       this.power=power;
   }
}
