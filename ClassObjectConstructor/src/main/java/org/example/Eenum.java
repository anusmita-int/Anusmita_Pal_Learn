package org.example;

enum Eenum {
    SUCESS,
    REVERT,
    PENDING,
    SUCCESS(100);
    private int code;
    Eenum()
    {
        System.out.println("Constructor");
    }
    Eenum(int code)
    {
        this.code=code;
        System.out.println("Parameterized Constructor");

    }
}
