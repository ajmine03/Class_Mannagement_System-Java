package com.mycompany.practice_tutorial;

public class VariableScope {

    static int x = 2; //Class

    public static void main(String[] args) {
        int y = 5; //Local
        System.out.println(x);
        System.out.println(y);

    }
}
