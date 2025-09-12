import java.util.Scanner;

public class O2c {
    public static void main(String[] args) {

        Scanner s1 = new Scanner(System.in);
        int poengsum;

        for (int i = 1; i <= 10; i++) {
            while (true) {
                System.out.print("Skriv inn din poengsum, student nr " + i +": ");
                poengsum = s1.nextInt();
                if (poengsum >= 0 && poengsum <= 100){
                    break;
                } else {
                    System.out.println("Ugyldig poengsum, tast inn på nytt");
                }
            }



            if (poengsum <= 39) {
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
            }
        }
    }
}

