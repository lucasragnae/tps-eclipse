package application;

import java.util.Scanner;

import listModule.ListExercise;

public class MainProgram {
	
	public boolean running=true;
	private Exercise exercise;

	public static void main(String[] args) {

			new MainProgram().run();
	}
	
	public void run()
	{
		Scanner scanner=new Scanner(System.in);
		
		while(running)
		{
			selectExercise(scanner);
			//ejercutar run en el ejercicio
			if(exercise!=null) exercise.run();
		}
		
		scanner.close();
		System.out.println("\nPrograma terminado");
		
	}
	
	public void selectExercise(Scanner scanner)
	{
		System.out.println("\nSelect an option: "+
				"\n0: Terminate program"+
				"\n1: Test exercise"+
				"\n2: TP");
		
		String userInput=scanner.nextLine();
		
		switch (userInput) {
		case "0": 
			running=false;
			break;
		case "1":
			//asignamos nuevo testExercise a exercise
			exercise = new TestExercise(scanner);
			break;
		case "2":
			exercise= new ListExercise(scanner);
			break;
		default:
			System.out.println("\nInvalid input, try again");
			selectExercise(scanner);
			break;
		}
	}

}
