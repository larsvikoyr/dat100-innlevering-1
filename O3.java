import java.util.Scanner;

public class O3 {
    public static void main(String[] args) {
    Scanner s1 = new Scanner(System.in);

        System.out.print("Skriv inn et positivt heltall: ");
        int heltall = s1.nextInt();

        if (heltall <= 0) {
            System.out.println("Heltallet må være positivt");
            main(args);
            return;
        }

        int fak = 1;

        for (int i = 1; i < heltall; i++){
            fak = fak * (i + 1);
        }
        System.out.println(fak);
    }
}
