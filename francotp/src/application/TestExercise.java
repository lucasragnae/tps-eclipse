package application;

import java.util.Scanner;

public class TestExercise extends Exercise {
    public TestExercise(Scanner scnr){super(scnr);}

    @Override
    protected void exerciseLogic(){
        System.out.println("\nWelcome to test exercise.");
        System.out.println("\nmm: Main menu");

        String userInput = scanner.nextLine().toLowerCase();
        if (userInput.equals("mm")) running = false;
            
        
    }

}
