package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//No. Stream is not a class in Java. Stream is an interface introduced in Java 8 under the java.util.stream package.
//A Stream is used to process a collection of data in a functional programming style.
//The stream() method is defined inside the Collection interface.
public class Strammain {
    public static  void main(String[] args)
    {
        List<Integer> res = new ArrayList<>(Arrays.asList(1,2,3));
        List<Integer>stream = res.stream().collect(Collectors.toList());
       res.stream().collect(Collectors.toSet()).forEach(n->System.out.println(n));
        System.out.println(stream);
       // System.out.println(stream1);
        //System.out.println(stream1.contains(1));
        List<String> list = new ArrayList<>(Arrays.asList("anu","subomoy"));
        String str =list.stream().collect(Collectors.joining());
        System.out.println(str);
        long count =list.stream().collect(Collectors.counting());
        System.out.println(count);

        List<Employee> employees = List.of(
                new Employee(1, "Rahul", "IT", 60000),
                new Employee(2, "Priya", "HR", 45000),
                new Employee(3, "Anu", "IT", 75000),
                new Employee(4, "Amit", "HR", 50000),
                new Employee(5, "Sneha", "Finance", 80000),
                new Employee(6, "Ravi", "IT", 55000)
        );
               Map<String,List<String>>ress =employees.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.mapping(employee -> employee.getName(),Collectors.toList())));
               System.out.println(ress);
               List<Integer> list2 = new ArrayList<>(Arrays.asList(2,3,4,5,6,3));
                List<Integer> list3=list2.stream().distinct().collect(Collectors.toList());
              List< Integer> endres=  list2.stream().sorted().collect(Collectors.toList());
              System.out.println(list3);

    }
}
