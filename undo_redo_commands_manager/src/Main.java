import model.ActionHistory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ActionHistory history = new ActionHistory("");
        Scanner scanner = new Scanner(System.in);
        String input;
        boolean isRunning = true;

        System.out.println("--- Gestor de Deshacer/Rehacer (Editor) ---");
        System.out.println("Comandos: undo | redo | status | exit");

        while (isRunning) {

            System.out.println("\n[EDITOR: '" + history.getCurrentState() + "']");
            System.out.print("Escribir o ingresar comando > ");
            input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            if (input.equalsIgnoreCase("undo")) {
                String newState = history.undo();
                System.out.println("Deshecho. Nuevo estado: '" + newState + "'");

            } else if (input.equalsIgnoreCase("redo")) {
                String newState = history.redo();
                System.out.println("Rehecho. Nuevo estado: '" + newState + "'");

            } else if (input.equalsIgnoreCase("status")) {
                System.out.println("--- Historiales de acciones ---");
                System.out.println("UNDO (Hecho): " + history.getUndoStatus());
                System.out.println("REDO (Deshecho): " + history.getRedoStatus());

            } else if (input.equalsIgnoreCase("exit")) {
                isRunning = false;
                System.out.println("Saliendo...");

            } else {
                String newContent = history.getCurrentState() + " " + input;
                history.execute(newContent.trim());
                System.out.println("Acción ejecutada.");
            }
        }

        scanner.close();
    }
}