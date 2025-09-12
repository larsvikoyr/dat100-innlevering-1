import java.util.Scanner;

public class O2b {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            System.out.print("Skriv poengsum: ");
            Scanner s1 = new Scanner(System.in);
            int poengsum = s1.nextInt();

            String ug = "Ugyldig poengsum";


            if (poengsum <= 0) {
                System.out.println(ug);
            } else if (poengsum <= 39) {
                System.out.println("F");
            } else if (poengsum <= 49) {
                System.out.println("E");
            } else if (poengsum <= 59) {
                System.out.println("D");
            } else if (poengsum <= 79) {
                System.out.println("C");
            } else if (poengsum <= 89) {
                System.out.println("B");
            } else if (poengsum <= 100) {
                System.out.println("A");
            } else {
                System.out.println(ug);
            }
        }
    }
}

