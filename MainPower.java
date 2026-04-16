import java.util.Scanner;

public class MainPower {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input element number: ");
        int elemen = input.nextInt();
         power[] png = new power[elemen];
         for (int i = 0; i <elemen; i++) {
            System.out.print("Input base number for "+ (i+1)+"th element: ");
            int basis = input.nextInt();
            System.out.print("Input exponent for "+ (i+1)+"th element: ");
            int exp = input.nextInt();
            png[i] = new power(basis, exp);
         }
         System.out.println("POWER RESULT USING BRUTEFORCE:");
         for (power p : png) {
            System.out.println(p.basenumber+"^"+ p.exponent+": "+p.powerBF(p.basenumber, p.exponent));
         }   
         System.out.println("POWER RESULT USING DEVIDE AND CONQUER:");
         for (power p : png) {
            System.out.println(p.basenumber+"^"+ p.exponent+": "+p.powerDC(p.basenumber, p.exponent));
         }
    }
}

