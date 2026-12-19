package Sheet1;

import java.util.Scanner;
public class ProblemH {
     public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
 
        double A = sc.nextDouble();
        double B = sc.nextDouble();
 
        double X = A / B;
 
        System.out.println("floor " + (long) A + " / " + (long) B + " = " + (long) Math.floor(X));
        System.out.println("ceil " + (long) A + " / " + (long) B + " = " + (long) Math.ceil(X));
        System.out.println("round " + (long) A + " / " + (long) B + " = " + Math.round(X));
    }
}