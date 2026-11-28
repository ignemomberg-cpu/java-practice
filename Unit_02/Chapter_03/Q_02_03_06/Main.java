package Unit_02.Chapter_03.Q_02_03_06;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);
        String S = scannerObj.nextLine();
        String S1 = scannerObj.nextLine();

        int count = 0;
        int firstIndex = -1;
        int thirdIndex = -1;

        for (int i = 0; i <= S.length() - S1.length(); i++) {
            String currentSub = S.substring(i, i + S1.length());

            if (currentSub.equals(S1)) {
                count++;

                if (count == 1) {
                    firstIndex = i;
                } else if (count == 3) {
                    thirdIndex = i;
                    break;
        }

        
    }
}
        System.out.println("First occurrence: " + firstIndex);
        System.out.println("Third occurrence: " + thirdIndex);
        
        scannerObj.close();
    }
}
    