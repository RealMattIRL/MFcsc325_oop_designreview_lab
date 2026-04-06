/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

 public static void main(String[] args) {

	 //Creating two classes for Freshman and Senior
	 //Have them extend Student b/c freshman and senior need name and age.
	 class Freshman extends Student{
		 int credits;

		 public Freshman(String name, short age, int credits) {
             super(name, age);
             this.credits = credits;
		 }

		 public int getCredits() {
			 return credits;
		 }

		 public void setCredits(int credits) {
			 this.credits = credits;
		 }

		 @Override //toString
		 public String toString() {
			 return "Freshman: " + getName() + " is " + getAge() + " years old and has " + credits + " credits";
		 }
	 }

	 class Senior extends Student{
		 int credits;

		 public Senior(String name, short age, int credits) {
             super(name,age);
			 if(credits < 85) //todo8
			 {
				 System.out.println("Not a senior");
				 this.credits = 0;
			 }
			 else
			 {
				 this.credits = credits;
			 }
		 }

		 public int getCredits() {
			 return credits;
		 }

		 public void setCredits(int credits) {
			 this.credits = credits;
		 }

		 @Override //toString
		 public String toString() {
			 return "Senior: " + getName() + " is " + getAge() + " years old and has " + credits + " credits";
		 }
	 }

		// ToDo 5: Fix the error

		// ToDo 6: Fix the constructor of the Student class

                // Todo 7: Create two classes for Freshman and Senior 

                // ToDo 8: The senior class should have a minimum of 85 credits  

		// ToDo 9: Add a toString method for the Student class
		// ToDo 10: Add a toString method for the Freshman class



		Student std1= new Student("James", (short)20); //gotta cast as a short or else, it assumes 20 is an int
                // ToDo 11: Add a toString method for the Senior class

		Freshman std2= new Freshman("James", (short)20, 12); // name, age, credits

                Senior std3 = new Senior("John", (short)30, 90);

		// ToDo 12: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

	 Scanner scan = new Scanner(System.in); //asks user for Students GPA

	 System.out.print("Enter the GPA of " + std1.getName() + ": ");
	 double gpa = scan.nextDouble();
	 std1.setGPA(gpa);

	 System.out.println(std1.getName() + "'s GPA is " + std1.getGPA()); //output GPA

		System.out.println(std1); //Output Student's info

                System.out.println(std2);

		// ToDo 13: add comments and explain your code

	}

}

