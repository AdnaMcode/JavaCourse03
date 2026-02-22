package morse;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MorseLogik logic = new MorseLogik();

        System.out.println("Välj konvertering:");
        System.out.println("1 = Engelska till Morsekod");
        System.out.println("2 = Morsekod till Engelska");
        System.out.print("Ditt val: ");

        String val = scanner.nextLine();

        if (val.equals("1")) {
            System.out.print("Skriv engelska: ");
            String inmatning = scanner.nextLine();
            try {
                String resultat = logic.tillMorse(inmatning);
                System.out.println("Morsekod: " + resultat);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } else if (val.equals("2")) {
            System.out.print("Skriv morsekod (separera bokstäver med mellanslag): ");
            String inmatning = scanner.nextLine();
            try {
                String resultat = logic.tillEngelska(inmatning);
                System.out.println("Engelska: " + resultat);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("Fel: Ogiltigt val. Skriv 1 eller 2.");
        }

        scanner.close();
    }
}


