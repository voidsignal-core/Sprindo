package util;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SaisieUtils {

    private static final Scanner scanner = new Scanner(System.in);

    private SaisieUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static int saisirEntierEntreBornes (int min, int max, String message) {
        int choix;
        while(true){
            try {
                System.out.print(message);
                choix = scanner.nextInt();

                if(choix >= min && choix <= max){
                    break;
                } else{
                    System.out.println("Erreur : la valeur doit être entre " + min + " et " + max + ".");
                }
            } catch(InputMismatchException e){
                System.out.println("Entrée invalide. Veuillez entrer un nombre entier.");
                scanner.next();
            }
        }
        return choix;
    }
}
