/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author RC_Student_lab
 */
 public class StaffHiring extends Staff {

    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    @Override
    public String getStaffHiringProcess() {
        if (staffNumber < 20) {
            return "Hiring process must start.";
        } else {
            return "No hiring needed.";
        }
    }

    public void printStaffHiring() {
        System.out.println("Staff Number: " + getStaffNumber());
        System.out.println("Staff Location: " + getStaffLocation());
        System.out.println("Hiring Decision: " + getStaffHiringProcess());
    }
}

