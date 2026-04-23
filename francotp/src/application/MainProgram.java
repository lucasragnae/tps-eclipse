package application;

import java.util.Scanner;
import ListModule.ListExercise;

public class MainProgram {

    private boolean running = true;
    private Exercise exercise;

    public static void main(String[] args) {
        new MainProgram().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);

        while (running) {
            selectExercise(scanner);

            if (exercise != null) {
                exercise.run();
            }
        }

        scanner.close();
        System.out.println("FINISHED");
    }

    private void selectExercise(Scanner scanner) {

        boolean validOption = false;

        while (!validOption) {

            System.out.println("\nSelect exercise:");
            System.out.println("0: Finish program");
            System.out.println("1: Test exercise");
            System.out.println("2: List exercise");

            String userInput = scanner.nextLine();

            switch (userInput) {

                case "0":
                    running = false;
                    validOption = true;
                    break;

                case "1":
                    exercise = new TestExercise(scanner);
                    validOption = true;
                    break;

                case "2":
                    exercise = new ListExercise(scanner);
                    validOption = true;
                    break;

                default:
                    System.out.println("Invalid value, try again");
            }
        }
    }
}