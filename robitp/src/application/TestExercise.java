package application;

import java.util.Scanner;

public class TestExercise extends Exercise {

	
	public TestExercise(Scanner scnr) { super(scnr); } //construc
	

	protected void exerciseLogic() {
		// TODO Auto-generated method stub
		System.out.println("\nWelcome to the test excercise."+
				"\nmm: Main menu.");
		
		String userInput = scanner.nextLine().toLowerCase();
		if(userInput.equals("mm")) 
		{
			running = false;
		}
		else 
		{
			System.out.println("\nInvalid input, try again.");
		}
		
		// System.out.println("TestExercise: "+running);

	}

} 
