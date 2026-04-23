package stackModule;

import application.Exercise;
import java.util.Scanner;

public class StackExercise extends Exercise {
    private int currentFase = 0;
    private boolean firstTime = true;
    private SimpleStack<String> list;

    public StackExercise(Scanner scnr) {
        super(scnr);
        chooseListType();
    }

    private void chooseListType() {
        boolean validOption = false;

        while (!validOption) {
            System.out.println("Choose stack type:");
            System.out.println("1. SimpleArrayStack");
            System.out.println("2. SimpleLinkedStack");

            String userInput = scanner.nextLine().trim();

            switch (userInput) {
                case "1" -> {
                    list = new SimpleArrayStack<>();
                    validOption = true;
                }
                case "2" -> {
                    list = new SimpleLinkedStack<>();
                    validOption = true;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    @Override
    protected void exerciseLogic() {
        switch (currentFase) {
            case 0 -> menuLogic();
            case 1 -> pushLogic();
            case 2 -> popLogic();
            case 3 -> peekLogic();
            case 4 -> clearLogic();
            default -> {
                System.out.println("Te equivocaste de numero perri");
                exerciseLogic();
            }
        }
    }

    private void menuLogic() {
        if (firstTime) {
            System.out.println("\nWelcome to stack exercise");
            firstTime = false;
        } else {
            showInformation();
        }

        boolean validOption = false;

        while (!validOption) {
            System.out.println("\nChoose an option: ");
            System.out.println("push: Push item");
            System.out.println("pop: Pop item");
            System.out.println("peek: Peek item");
            System.out.println("clear: Clear stack");
            System.out.println("mm: Main menu");

            String userInput = scanner.nextLine().trim().toLowerCase();

            switch (userInput) {
                case "push" -> {
                    currentFase = 1;
                    validOption = true;
                }
                case "pop" -> {
                    currentFase = 2;
                    validOption = true;
                }
                case "peek" -> {
                    currentFase = 3;
                    validOption = true;
                }
                case "clear" -> {
                    currentFase = 4;
                    validOption = true;
                }
                case "mm" -> {
                    running = false;
                    validOption = true;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void pushLogic() {
        boolean keepAdding = true;

        while (keepAdding) {
            System.out.println("\nWrite the item you want to add:");
            String newItem = scanner.nextLine();

            list.push(newItem);

            showInformation();
            keepAdding = askRepeat();
        }

        currentFase = 0;
    }

    private void popLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe stack is empty");
            currentFase = 0;
            return;
        }

        boolean keepRemoving = true;

        while (keepRemoving) {
            String element = list.pop();
            System.out.println("\nDeleted element was: " + element);

            showInformation();

            if (list.isEmpty()) {
                System.out.println("The stack is now empty");
                keepRemoving = false;
            } else {
                keepRemoving = askRepeat();
            }
        }
        currentFase = 0;
    }

    private void peekLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe stack is empty");
            currentFase = 0;
            return;
        }

        String element = list.peek();
        System.out.println("\nLast element is: " + element);

        currentFase = 0;
    }

    private void clearLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe stack is already empty");
        } else {
            list.clear();
            System.out.println("\nStack cleared");
            showInformation();
        }

        currentFase = 0;
    }

    // Metodos Auxileares
    private void showInformation() {
        System.out.println("Stack size: " + list.size());
        System.out.println("Stack is empty: " + list.isEmpty());
    }

    private boolean askRepeat() {
        // Pregunta si quiere repetir la operacion
        boolean validInput = false;
        boolean repeat = false;

        while (!validInput) {
            System.out.println("Do you want to repeat the operation? yes/no");
            String userInput = scanner.nextLine();

            switch (userInput) {
                case "yes" -> {
                    repeat = true;
                    validInput = true;
                }
                case "no" -> {
                    repeat = false;
                    validInput = true;
                }
                default -> System.out.println("Invalid input");
            }
        }

        return repeat;
    }

}
