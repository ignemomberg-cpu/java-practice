import java.util.Scanner;
public class practicequiz {
    public static void main(String[] args) {
       Scanner scannerObj = new Scanner(System.in);
       
       double W = Double.parseDouble(scannerObj.nextLine()); 
       int L = Integer.parseInt(scannerObj.nextLine()); 

       if (W <= 0){
        System.out.println("Invalid item");
       } else if (W > 30 || L > 100){
        System.out.println("Too big");
       } else if ((W <= 0.5) && (L < 40)) {
        System.out.println("Use a letter");
       } else {
        System.out.println("Use a parcel");
       }

       scannerObj.close();
    }
}

