
package com.mycompany.abetriamykereinier;

import java.util.Scanner;
        
public class AbetriaMykeReinier {

    public static void main(String[] args) {
        
      
        final int passinggrade = 75;
        
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Enter Your Full Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Your Grade in Math: ");
        int Grademath = scanner.nextInt();
        
        System.out.print("Enter Your Grade in Science: ");
        int Gradescience = scanner.nextInt();
        
        System.out.print("Enter Your Grade in English: ");
        int Gradeenglish = scanner.nextInt();
        
        double average = (Grademath + Gradescience + Gradeenglish ) / 3;
        int roundedaverage = (int) average;
      
        boolean passed = roundedaverage >= passinggrade;
        char Remarks = passed ? 'P' : 'F';
        
        System.out.println("Student Name: " + name);
        System.out.println("Math grade: " + Grademath);
        System.out.println("Science grade: " + Gradescience);
        System.out.println("English grade: " + Gradeenglish);
        System.out.println("Rounded Average: " + average);
        System.out.println("Passed: " + passed );
        System.out.println("Remarks: " + Remarks );
        
        
        
        scanner.close();
    }
}
