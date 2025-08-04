/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author RC_Student_lab
 */
 import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of staff members: ");
        int number = input.nextInt();
        input.nextLine(); // Consume newline

        System.out.print("Enter staff location: ");
        String location = input.nextLine();

        StaffHiring staffHiring = new StaffHiring(number, location);
        System.out.println("\n--- Hiring Report ---");
        staffHiring.printStaffHiring();

        input.close();
    }
}
