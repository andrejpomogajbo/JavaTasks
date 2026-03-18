package com.company;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {

        try
        {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        }
        catch (UnsupportedEncodingException e)
        {
            e.printStackTrace();
        }

        System.out.println("Задание 1.  Поменять местами максимальный и минимальный элементы массива. Вывести измененный массив на экран");
        System.out.println("=============================================================================================================");

        Task1 task1 = new Task1();
        task1.solveTask1();

        System.out.println("=============================================================================================================");
        System.out.println("Задание 2. Число элементов i-й строки, значения которых меньше заданного значения");
        System.out.println("=============================================================================================================");

        Task2 task2 = new Task2();
        task2.solveTask2();

        System.out.println("=============================================================================================================");
        System.out.println("Задание 3. Написать на вход в качестве аргумента два параметра - числа а и б. Если произведение двух чисел больше 20, " +
                           "то вычислить котангенс второго числа в противном случае первое число разделить на 3");
        System.out.println("=============================================================================================================");

        Task3 task3 = new Task3();
        task3.soleTask3();

    }



}
