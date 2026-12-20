import java.util.*;

public class facto{
	public static void main(String as[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter no: ");
		int a=1,i=1,n = sc.nextInt();
		for(;i<=n;i++){
			a=a*i;
		}
		System.out.println("Factorial of "+n+" = "+a);
	}
}
