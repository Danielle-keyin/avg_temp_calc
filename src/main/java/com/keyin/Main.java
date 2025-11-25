package com.keyin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("How many temperature readings? ");
        int count = scanner.nextInt();

        double[] temps = new double[count];
        double sum = 0;

        for (int i = 0; i < count; i++) {
            System.out.print("Enter temperature #" + (i + 1) + ": ");
            temps[i] = scanner.nextDouble();
            sum += temps[i];
        }

        double average = sum / count;

        int aboveCount = 0;
        for (double temp : temps) {
            if (temp > average) {
                aboveCount++;
            }
        }

        System.out.println("\nAverage temperature: " + average);
        System.out.println("Days above average: " + aboveCount);

        scanner.close();
    }
}
