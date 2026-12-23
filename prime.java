import java.util.*;

public static void main(String as[]){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a no: ");
	int i,n=sc.nextInt();
	for(i=2;i<=n/2;i++){
		if(n%i==0){
			i=n;
		}
	}
	if(i==n+1){
		System.out.println(n+" is not a prime");
	}else{
		System.out.println(n+" is a prime");
	}
}
