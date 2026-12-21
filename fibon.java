import java.util.*;
public class fibon{
	public static void main(String as[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no: ");
		int n = sc.nextInt();
		fibo(n);
	} 
	static void fibo(int n,int c,int a,int b){
		if(c<=n){
			System.out.print(a+b+" ");
			fibo(n,c+1,b,a+b);
		}
	}
	static void fibo(int n){
		if(n>0){
			System.out.print("0 ");
			if(n>1){
				System.out.print("1 ");
			}
			fibo(n,3,0,1);
		}
	}
}
