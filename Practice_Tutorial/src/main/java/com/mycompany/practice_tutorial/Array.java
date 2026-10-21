package com.mycompany.practice_tutorial;

public class Array {

    public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "mango"};
        System.out.println(fruits[0]);
        System.out.println(fruits[1]);
        System.out.println(fruits[2]);

        fruits[2] = "pineapple"; //array value can be changeable
        System.out.println(fruits[2]);

        int numbOfFruits = fruits.length; // array length function;
        System.out.println("The numb of fruits is = " + numbOfFruits);

        System.out.println("===========================================");
        System.out.println("Using for loop to access array");
        System.out.println("===========================================");

        for (int i = 0; i < numbOfFruits; i++) {
            System.out.println(fruits[i]);
        }

    }
}
