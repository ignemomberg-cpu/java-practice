package Unit_02.Chapter_04.Q_02_04_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int turns = 0;
        int totalPoints = 0;
        int turnScore = 0;

        while (turnScore != 180) {
            int dart1 = Integer.parseInt(scannerObj.nextLine());
            int dart2 = Integer.parseInt(scannerObj.nextLine());
            int dart3 = Integer.parseInt(scannerObj.nextLine());

            turnScore = dart1 + dart2 + dart3;
            turns++;
            totalPoints += turnScore;
        }
        if (turns == 1) {
            System.out.println("It took 1 turn to hit 180.");
        } else {
            System.out.println("It took " + turns + " turns to hit 180.");
        }

        System.out.println("Total points thrown: " + totalPoints);
        scannerObj.close();
    }
}