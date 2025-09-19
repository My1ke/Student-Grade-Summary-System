
package com.mycompany.abetriamykereinier;

// open scanner
import java.util.Scanner;
        
public class AbetriaMykeReinier {
    public static void main(String[] args) {

        //Open variable Scanner    
        Scanner scanner = new Scanner(System.in);

        // Based final Passing Grade in the Philippines    
        final int passinggrade = 75;

        //Enter your Name _Declares    
        System.out.print("Enter Your Full Name: ");
        String name = scanner.nextLine();
            
        //Input grade Math
        System.out.print("Enter Your Grade in Math: ");
        int Grademath = scanner.nextInt();

        //Input grade Science
        System.out.print("Enter Your Grade in Science: ");
        int Gradescience = scanner.nextInt();

        //Input grade English
        System.out.print("Enter Your Grade in English: ");
        int Gradeenglish = scanner.nextInt();

        // Input your grades in math, science and english get the total sum AND divide the number of subject
        double average = (Grademath + Gradescience + Gradeenglish ) / 3;

        // Declares the total average as a interger(real number)    
        int roundedaverage = (int) average;

        // Declares the comparison of student's total grade to its passing grade
        boolean passed = roundedaverage >= passinggrade;
            
        // Declares when the student passed or failed   
        char Remarks = passed ? 'P' : 'F';

        // Declares the Grading System Unit
        System.out.println("======== GRADING SYSTEM UNIT ========");
        System.out.println(" ");    

        // Declares Student Name, Math Grade, Science Grade, English Grade, Total Rounded Average, Passed and Remarks    
        System.out.println("Student Name: " + name);
        System.out.println("Math grade: " + Grademath);
        System.out.println("Science grade: " + Gradescience);
        System.out.println("English grade: " + Gradeenglish);
        System.out.println("Rounded Average: " + average);
        System.out.println("Passed: " + passed );
        System.out.println("Remarks: " + Remarks );
        
        
        //scanner closed
        scanner.close();
    }
}

//END
