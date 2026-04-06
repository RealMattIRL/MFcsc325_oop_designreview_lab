/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

//extends makes it a child
public class Student extends Human {
    //field for GPA
    private double GPA;

    public Student(String name, short age) {
        super(name, age);
    }


    // ToDo 1: Make this class a child of Human

	// ToDo 2: Fix the resulting errors

	// ToDo 3: Add a field for GPA and create a setter and a getter

    //Getting and Setters for GPA
    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    //need implement the address getter and setters b/c they are abstract methods (not implemented) in Human.
    // Classes that inherit abstract methods need to implement them.
    @Override
    public String getAddress() {
        return "";
    }

    @Override
    public void setAddress(String address) {

    }

    @Override
    public String toString() {
        return "Student: " + getName() + " is " + getAge() + " years old and has a GPA of " + getGPA();
    }

    // ToDo 4: Add comments to your code
}
