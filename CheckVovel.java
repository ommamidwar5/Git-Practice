import java.util.*;
public class CheckVovel{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter alphabet :");
		char ch  = sc.next().toLowerCase().charAt(0);
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
			System.out.println("Entered alphabet is Vowel "+ch);
		}
		else{
			System.out.println("Entered alphabet is not vowel"+ch);
		}
	
  }
}