package com.company;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Scanner;

public class Task1
{

    public void solveTask1()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите длину массива: ");

        int[] array = new int[scanner.nextInt()];

        for (int i = 0; i < array.length; i++) {
            System.out.println(String.format("Введите %d-й элемент массива:", i));
            array[i] = scanner.nextInt();
        }

        System.out.println("Исходный массив: " + Arrays.toString(array));

        int maxIndex = getMaxIndex(array);
        int minIndex = getMinIndex(array);

        int temp = array[maxIndex];
        array[maxIndex] = array[minIndex];
        array[minIndex] = temp;

        System.out.println("Измененный массив: " + Arrays.toString(array));
    }

    private static int getMaxIndex(int[] array)
    {
        int maxIndex = 0;

        for(int i = 1; i < array.length; i++) {
            if(array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private static int getMinIndex(int[] array)
    {
        int minIndex = 0;

        for(int i = 1; i < array.length; i++) {
            if(array[i] < array[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }
}
