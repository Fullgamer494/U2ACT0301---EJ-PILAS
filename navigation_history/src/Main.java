import model.BrowserHistory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BrowserHistory history = new BrowserHistory("home.com");
        Scanner scanner = new Scanner(System.in);
        String input;
        boolean isRunning = true;

        System.out.println("Página inicial: " + history.getCurrentUrl());
        System.out.println("Comandos: back | forward | status | exit");

        while (isRunning) {

            System.out.print("\n[ACTUAL: " + history.getCurrentUrl() + "] > ");
            input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            if (input.equalsIgnoreCase("back")) {
                String oldUrl = history.getCurrentUrl();
                String newUrl = history.back();
                if (oldUrl.equals(newUrl)) {
                    System.out.println("No se puede retroceder más.");
                } else {
                    System.out.println("Retrocediendo a: " + newUrl);
                }

            } else if (input.equalsIgnoreCase("forward")) {
                String oldUrl = history.getCurrentUrl();
                String newUrl = history.forward();
                if (oldUrl.equals(newUrl)) {
                    System.out.println("No hay avance disponible.");
                } else {
                    System.out.println("Avanzando a: " + newUrl);
                }

            } else if (input.equalsIgnoreCase("status")) {
                System.out.println("--- Historiales ---");
                System.out.println("BACK: " + history.getBackHistoryStatus());
                System.out.println("FORWARD: " + history.getForwardHistoryStatus());

            } else if (input.equalsIgnoreCase("exit")) {
                isRunning = false;
                System.out.println("Saliendo...");

            } else {
                history.visit(input);
                System.out.println("Visitando: " + input);
            }
        }

        scanner.close();
    }
}