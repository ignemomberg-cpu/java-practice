package Unit_02.Chapter_04.Q_02_04_01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        String N = scannerObj.nextLine();

         while (!N.equals("A girl has no name")){
            System.out.println("hello " + N + "!");
            System.out.println("NEXT!");

            N = scannerObj.nextLine();
                
         }
         
         System.out.println("*sweats profusely*");
         
         scannerObj.close();
    }
}