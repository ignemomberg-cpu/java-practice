import java.util.Scanner;
public class practicequiz2 {
    public static void main(String[] args) {
        Scanner scannerObj = new Scanner(System.in);

        double m1 = Double.parseDouble(scannerObj.nextLine());
        double m2 = Double.parseDouble(scannerObj.nextLine());
        double m3 = Double.parseDouble(scannerObj.nextLine());
        System.out.println("Did you volunteer in  the last year? (yes/no)");
        String V = scannerObj.nextLine();

        double average = (m1 + m2 + m3) / 3.0;

        if (m1 < 50 || m2 < 50 || m3 < 50 || average < 70) {
            System.out.println("not eligible");
        } else if (average >= 90 && (V.equals("yes") )) {
            System.out.println("full scholarship");
        } else if (average >= 80) {
            System.out.println("partial scholarship");
        } else {
            System.out.println("waitlist");
        }

        scannerObj.close();
    }
}

