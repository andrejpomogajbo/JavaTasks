package com.company;

import java.util.Random;
import java.util.Scanner;

public class Task2
{
    public void solveTask2()
    {
        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        System.out.println("Введите количество строк: ");
        int rows = scanner.nextInt();

        System.out.println("Введите количество столбцов: ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(100);
            }
        }

        System.out.println("Сгенерированная матрица:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Введите значение: ");
        int threshold = scanner.nextInt();

        System.out.println("Результаты:");
        for (int i = 0; i < rows; i++) {
            int count = 0;
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] < threshold) {
                    count++;
                }
            }
            System.out.printf("В строке %d количество элементов меньше %d: %d%n",
                    i, threshold, count);
        }

        scanner.close();
    }
}
