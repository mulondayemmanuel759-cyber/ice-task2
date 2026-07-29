/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.weightloss;

/**
 *
 * @author Student
 */
public class Weightloss {

    public static void main(String[] args) {

        // Weight loss data for 3 gyms over 3 months
        double[][] weightLoss = {
            {10, 20, 27},  // Gym 1
            {22, 5, 20},   // Gym 2
            {30, 20, 10}   // Gym 3
        };

        // Calculate total and average for each gym
        for (int i = 0; i < weightLoss.length; i++) {

            double total = 0;

            for (int j = 0; j < weightLoss[i].length; j++) {
                total += weightLoss[i][j];
            }

            double average = total / weightLoss[i].length;

            System.out.println("Gym " + (i + 1));
            System.out.println("Month 1: " + weightLoss[i][0] + " kg");
            System.out.println("Month 2: " + weightLoss[i][1] + " kg");
            System.out.println("Month 3: " + weightLoss[i][2] + " kg");
            System.out.println("Total weight loss: " + total + " kg");
            System.out.println("Average weight loss: " + average + " kg");
            System.out.println("-------------------------");
        }
    }
}
    

