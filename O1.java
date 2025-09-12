import java.util.Scanner;
//importerer scanner for å få input fra bruker i konsoll

public class O1 {
    public static void main(String[] args) {
        //printer ut første tekst
        System.out.print("Skriv inn bruttoinntekt: ");
        //lager scannerobjekt s1
        Scanner s1 = new Scanner(System.in);
        //leser inn brukerinput og lagrer som integer brutto
        int brutto = s1.nextInt();

        double maksTrinn1 = (306050-217401)*0.017;
        int maksTrinn1Int = (int) maksTrinn1;

        double maksTrinn2 = (697150-306051)*0.04;
        int maksTrinn2Int = (int) maksTrinn2;

        double maksTrinn3 = (942400-697151)*0.137;
        int maksTrinn3Int = (int) maksTrinn3;

        double maksTrinn4 = (1410750-942401)*0.167;
        int maksTrinn4Int = (int) maksTrinn4;
        

        if (brutto<217400){
            System.out.println("Null trinnskatt");
        } else if (brutto<=306050) {
            // TRINN 1
            double trinn1 = (brutto-217400)*0.017;
            int trinn1Int = (int) trinn1;
            System.out.println("Du skal betale kr " + trinn1Int + ",- i trinnskatt. (Trinn 1)");
        } else if (brutto<=697150) {
            // TRINN 2
            double trinn2 = (brutto-306050)*0.04;
            int trinn2Int = (int) trinn2;
            System.out.println("Du skal betale kr " +  (trinn2Int + maksTrinn1Int) + ",- i trinnskatt. (Trinn 2)");
        } else if (brutto<=942400) {
            // TRINN 3
            double trinn3 = (brutto-697150)*0.137;
            int trinn3Int = (int) trinn3;
            System.out.println("Du skal betale kr " + (trinn3Int + maksTrinn1Int + maksTrinn2Int) + ",- i trinnskatt. (Trinn 3)");
        } else if (brutto<=1410750) {
            // TRINN 4
            double trinn4 = (brutto-942400)*0.167;
            int trinn4Int = (int) trinn4;
            System.out.println("Du skal betale kr " + (trinn4Int + maksTrinn1Int + maksTrinn2Int + maksTrinn3Int) + ",- i trinnskatt (Trinn 4)");
        } else {
            // TRINN 5
            double trinn5 = (brutto-1410750)*0.177;
            int trinn5Int = (int) trinn5;
            System.out.println("Du skal betale kr " + (trinn5Int + maksTrinn1Int + maksTrinn2Int + maksTrinn3Int + maksTrinn4Int) + ",- i trinnskatt (Trinn 5)");
        }
        //System.out.println(maksTrinn2Int);
    }
}
