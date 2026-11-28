package Unit_02.Chapter_05.Q_02_05_01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int H = Integer.parseInt(scannerObj.nextLine());
        int W = Integer.parseInt(scannerObj.nextLine());

        for (int row = 0; row < H; row++) {
            for (int col = 0; col < W; col++) {
                System.out.print("*");
            }
            
            System.out.println();
        }

        scannerObj.close();
    }
}