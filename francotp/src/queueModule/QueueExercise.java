package queueModule;

import application.Exercise;
import java.util.Scanner;

public class QueueExercise extends Exercise {
    private int currentFase = 0;
    private boolean firstTime = true;
    private SimpleQueue<String> list;

    public QueueExercise(Scanner scnr) {
        super(scnr);
        chooseListType();
    }

    private void chooseListType() {
        boolean validOption = false;

        while (!validOption) {
            System.out.println("Choose queue type:");
            System.out.println("1. SimpleArrayQueue");
            System.out.println("2. SimpleLinkedQueue");

            String userInput = scanner.nextLine().trim();

            switch (userInput) {
                case "1" -> {
                    list = new SimpleArrayQueue<>();
                    validOption = true;
                }
                case "2" -> {
                    list = new SimpleLinkedQueue<>();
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
            case 1 -> enqueueLogic();
            case 2 -> dequeueLogic();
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
            System.out.println("\nWelcome to queue exercise");
            firstTime = false;
        } else {
            showInformation();
        }

        boolean validOption = false;

        while (!validOption) {
            System.out.println("\nChoose an option: ");
            System.out.println("enq: Enqueue item");
            System.out.println("deq: Dequeue item");
            System.out.println("peek: Peek item");
            System.out.println("clear: Clear queue");
            System.out.println("mm: Main menu");

            String userInput = scanner.nextLine().trim().toLowerCase();

            switch (userInput) {
                case "enq" -> {
                    currentFase = 1;
                    validOption = true;
                }
                case "deq" -> {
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

    private void enqueueLogic() {
        boolean keepAdding = true;

        while (keepAdding) {
            System.out.println("\nWrite the item you want to add:");
            String newItem = scanner.nextLine();

            list.enqueue(newItem);

            showInformation();
            keepAdding = askRepeat();
        }

        currentFase = 0;
    }

    private void dequeueLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe queue is empty");
            currentFase = 0;
            return;
        }

        boolean keepRemoving = true;

        while (keepRemoving) {
            String element = list.dequeue();
            System.out.println("\nDeleted element was: " + element);

            showInformation();

            if (list.isEmpty()) {
                System.out.println("The queue is now empty");
                keepRemoving = false;
            } else {
                keepRemoving = askRepeat();
            }
        }
        currentFase = 0;
    }

    private void peekLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe queue is empty");
            currentFase = 0;
            return;
        }

        String element = list.peek();
        System.out.println("\nFirst element is: " + element);

        currentFase = 0;
    }

    private void clearLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe queue is already empty");
        } else {
            list.clear();
            System.out.println("\nQueue cleared");
            showInformation();
        }

        currentFase = 0;
    }

    // Metodos Auxileares
    private void showInformation() {
        System.out.println("Queue size: " + list.size());
        System.out.println("Queue is empty: " + list.isEmpty());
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
