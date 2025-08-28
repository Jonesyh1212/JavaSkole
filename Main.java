import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Udskriver "Jonesy" i konsollen
        System.out.println("Jonesy");
        // Beder brugeren om at indtaste sit navn
        String name = input.nextLine();
        // Udskriver brugerens navn i konsollen
        System.out.println("Dit navn er: " + name);
        String Namelast = input.nextLine ();
        System.out.println("Dit efternavn er: " + Namelast);
    }

}