package com.company;

import java.util.Scanner;

public class Task3
{
    void soleTask3()
    {
        try
        {
            Scanner scanner = new Scanner(System.in);

            int firstValue = scanner.nextInt();
            int secondValue = scanner.nextInt();

            int product = firstValue * secondValue;
            int result;

            if (product > 20) {
                result = (int) (Math.cos(secondValue) / Math.sin(secondValue));
            } else {
                result = firstValue / 3;
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргументы должны быть числами");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка при вычислении котангенса: " + e.getMessage());
        }
    }
}
