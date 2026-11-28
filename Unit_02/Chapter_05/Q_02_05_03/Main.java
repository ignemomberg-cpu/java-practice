package Unit_02.Chapter_05.Q_02_05_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        int P = Integer.parseInt(scannerObj.nextLine());
       
        for (int row = P; row >= 1; row--) {
            for (int num = row; num >= 1; num--) {
                System.out.print(num);

                if (num > 1) {
                    System.out.print(" ");
                }
            }
          
            System.out.println();
        }
        scannerObj.close();
    }
}