package util;

import view.Message;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SaisieUtils {

    private static final Scanner scanner = new Scanner(System.in);

    private SaisieUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static int saisirEntierEntreBornes(int min, int max, String message, String erreur) {
        int choix;
        while (true) {
            try {
                System.out.print(message);
                choix = scanner.nextInt();


                if (choix >= min && choix <= max) {
                    break;
                } else {
                    System.out.println(erreur);
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrée invalide. Veuillez entrer un nombre entier.\n");
                scanner.next();
            }
        }
        scanner.nextLine();
        return choix;
    }

    public static String saisirTexteOuAnnuler(String message) {
        System.out.println(message);
        return scanner.nextLine().trim();
    }
}
