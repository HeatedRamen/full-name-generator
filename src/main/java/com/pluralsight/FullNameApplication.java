package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    static Scanner input = new Scanner(System.in);
    static String[] userName = new String[4];

    public static void main(String[] args) {

        promptUser();
        String fullName = "";

        for (String name : userName){
            // If name is empty skip it
            if (name.isEmpty()){
                continue;
            }
            // Special print for suffixes
            else if (name.equals(userName[3])) {
                fullName += ", ";
                fullName += name.trim();
            }
            // Special print for last name to remove extra spacings
            else if (name.equals(userName[2])){
                fullName += name.trim();
            }
            // "Default" name printing
            else {
                fullName += name.trim();
                fullName += " ";
            }
        }
        // Output the full name
        println(fullName);
    }

    static void promptUser(){

        // Prompt user for name
        println("Please enter your name");
        println("First name");
        userName[0] = input.nextLine();
        println("Middle Name");
        userName[1] = input.nextLine();
        println("Last Name");
        userName[2] = input.nextLine();
        println("Suffix");
        userName[3] = input.nextLine();

    }
    static void println(String message){System.out.println(message);}
}
