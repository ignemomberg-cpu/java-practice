package Unit_02.Chapter_06.Q_02_06_02;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);

        String M = scannerObj.nextLine();
        int K1 = Integer.parseInt(scannerObj.nextLine());
        int K2 = Integer.parseInt(scannerObj.nextLine());
        int K3 = Integer.parseInt(scannerObj.nextLine());

        int[] keys = {K1, K2, K3};
        int keyIndex = 0;
        String encrypted = "";

        for (int i = 0; i < M.length(); i++) {
            char ch = M.charAt(i);

            if (ch >= 'A' && ch <= 'Z') { 
                int currentKey = keys[keyIndex % 3];                    
                int shiftedPos = ((ch - 'A' + currentKey) % 26 + 26) % 26;
                encrypted += (char) ('A' + shiftedPos);
                keyIndex++;

            } else if (ch >= 'a' && ch <= 'z'){
                int currentKey = keys[keyIndex % 3];
                int shiftedPos = ((ch - 'a' + currentKey) % 26 + 26) % 26;
                encrypted += (char) ('a' + shiftedPos);
                keyIndex++;

            } else {
                encrypted += ch;
            }
        }
        
        System.out.println(encrypted);
        scannerObj.close();
    }
}
