package Unit_02.Chapter_04.Q_02_04_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int dartsThrown = 0;
        int distance = 11;
        
        while (distance > 10) {
        String[] parts = scannerObj.nextLine().split(" ");
        int x = Integer.parseInt(parts[0]);
        int y = Integer.parseInt(parts[1]);
       
        distance = Math.abs(x) + Math.abs(y);
        dartsThrown++;

        }

        System.out.println("Darts thrown: " + dartsThrown);
        System.out.println("Bullseye distance: " + distance);

        scannerObj.close();
    }
}