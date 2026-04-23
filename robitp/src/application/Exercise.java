package application;
import java.util.Scanner;

public abstract class Exercise {

		protected boolean running=true;
		protected Scanner scanner;
		
		public Exercise(Scanner scnr){scanner=scnr;} //contruc
		
		public void run()
		{
			while(running) exerciseLogic();
			//System.out.println("exercise: "+running);
		}
		
		protected abstract void exerciseLogic();
}

