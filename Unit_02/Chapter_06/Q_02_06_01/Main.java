package Unit_02.Chapter_06.Q_02_06_01;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);

        String M = scannerObj.nextLine();
        int K = Integer.parseInt(scannerObj.nextLine());
        
        String encrypted = "";

        for (int i = 0; i < M.length(); i++) {
            char ch = M.charAt(i);

            if (ch == ' ') {
                encrypted += ' ';
            } else {
                int shiftedPos = ((ch - 'A' + K) % 26 + 26) % 26; // 
                char encryptedChar = (char) ('A' + shiftedPos);
                encrypted += encryptedChar;
            }
        }

        System.out.println(encrypted);

        scannerObj.close();
    }
}