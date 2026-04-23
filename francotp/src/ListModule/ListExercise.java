package ListModule;

import application.Exercise;
import java.util.Scanner;

public class ListExercise extends Exercise {
    private int currentFase = 0;
    private boolean firstTime = true;
    private SimpleList<String> list;

    public ListExercise(Scanner scnr) {
        super(scnr);
        chooseListType();
    }

    private void chooseListType() {
        boolean validOption = false;

        while (!validOption) {
            System.out.println("Choose list type:");
            System.out.println("1. SimpleArrayList");
            System.out.println("2. SimpleLinkedList");

            String userInput = scanner.nextLine().trim();

            switch (userInput) {
                case "1" -> {
                    list = new SimpleArrayList<>();
                    validOption = true;
                }
                case "2" -> {
                    list = new SimpleLinkedList<>();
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
            case 1 -> addLogic();
            case 2 -> removeByIndexLogic();
            case 3 -> removeByRefLogic();
            case 4 -> clearLogic();
            default -> {
                System.out.println("Te equivocaste de numero perri");
                exerciseLogic();
            }
        }
    }

    private void menuLogic() {
        if (firstTime) {
            System.out.println("\nWelcome to list exercise");
            firstTime = false;
        } else {
            showFullList();
        }

        boolean validOption = false;

        while (!validOption) {
            System.out.println("\nChoose an option: ");
            System.out.println("add: Add item");
            System.out.println("rem ind: Remove by index");
            System.out.println("rem ref: Remove by reference");
            System.out.println("clear: Clear list");
            System.out.println("mm: Main menu");

            String userInput = scanner.nextLine().trim().toLowerCase();

            switch (userInput) {
                case "add" -> {
                    currentFase = 1;
                    validOption = true;
                }
                case "rem ind" -> {
                    currentFase = 2;
                    validOption = true;
                }
                case "rem ref" -> {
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

    private void addLogic() {
        boolean keepAdding = true;

        while (keepAdding) {
            System.out.println("\nWrite the item you want to add:");
            String newItem = scanner.nextLine();

            list.add(newItem);

            showFullList();
            keepAdding = askRepeat();
        }

        currentFase = 0;
    }

    private void removeByIndexLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe list is empty");
            currentFase = 0;
            return;
        }

        boolean keepRemoving = true;

        while (keepRemoving) {
            System.out.println("\nWrite the index you want to remove:");
            String userInput = scanner.nextLine();

            try {
                int index = Integer.parseInt(userInput);

                if (index >= 0 && index < list.size()) {
                    list.remove(index);
                    showFullList();

                    if (list.isEmpty()) {
                        System.out.println("The list is now empty");
                        keepRemoving = false;
                    } else {
                        keepRemoving = askRepeat();
                    }
                } else {
                    System.out.println("Invalid index");
                }

            } catch (Exception e) {
                System.out.println("Tenes que ingresar un numero perri");
            }
        }

        currentFase = 0;
    }

    private void removeByRefLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe list is empty");
            currentFase = 0;
            return;
        }

        boolean keepRemoving = true;

        while (keepRemoving) {
            System.out.println("\nWrite the item you want to remove:");
            String itemToRemove = scanner.nextLine();

            if (list.remove(itemToRemove)) {
                showFullList();

                if (list.isEmpty()) {
                    System.out.println("The list is now empty");
                    keepRemoving = false;
                } else {
                    keepRemoving = askRepeat();
                }

            } else {
                System.out.println("That item is not in the list");
            }
        }

        currentFase = 0;
    }

    private void clearLogic() {
        if (list.isEmpty()) {
            System.out.println("\nThe list is already empty");
        } else {
            list.clear();
            System.out.println("\nList cleared");
            showFullList();
        }

        currentFase = 0;
    }

    // Metodos Auxileares
    private void showFullList() {
        // mostrar todos los elementos separados por comas
        // Ej: Hola, 33, pablito
        String fullList = "";
        for (int i = 0; i < list.size(); i++) {
            fullList += list.get(i);
            if (i < list.size() - 1)
                fullList += ", ";
        }
        System.out.println("\nList content: " + fullList);
        System.out.println("List size: " + list.size());
        System.out.println("List is empty: " + list.isEmpty());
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
