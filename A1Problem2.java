import java.util.Scanner;

public class A1Problem2 {
    public static void main(String x[]){
        Scanner ab = new Scanner(System.in);

        int a = ab.nextInt();
        int b = ab.nextInt();

        int c = a - b ;

        c = c < 0 ? -c : c;
        System.out.println(c);
    }
    
}

