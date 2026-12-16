package org.example;

public class Unchecked {
    public static void main(String[] args)
    {
        int[] arr = new int[]{10,13,23,24};
        try {
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
