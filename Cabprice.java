import java.util.Scanner;
public class Cabprice {
    public static void main (String x[]){

        Scanner ab = new Scanner(System.in);
        System.out.printf("Enter service price of first cab :");
        int a = ab.nextInt();
        
        System.out.printf("Enter service price of second cab :");
        int b = ab.nextInt();

        String result = ( a == b )? "ANY" : ( a < b ? "FIRST" : "SECOND");

        System.out.printf(result);

    }
    
}
