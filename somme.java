import java.util.Scanner;

public class Somme {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Demande des deux nombres
        System.out.print("Entrez le premier nombre : ");
        double nombre1 = scanner.nextDouble();

        System.out.print("Entrez le deuxième nombre : ");
        double nombre2 = scanner.nextDouble();

        // Calcul de la somme
        double somme = nombre1 + nombre2;

        // Affichage du résultat
        System.out.println("La somme est : " + somme);

        scanner.close();
    }
}