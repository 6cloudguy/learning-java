import java.util.*;

public class dtls{
	public static void main(String as[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Name: ");
		String name=sc.nextLine();
		System.out.print("Enter age: ");
		int age=sc.nextInt();
		System.out.print("Enter College: ");
		sc.nextLine();
		String clg=sc.nextLine();
		System.out.print("Enter CGPA: ");
		float cgpa=sc.nextFloat();

		System.out.println("\n\nName : "+name);
		System.out.println("Age : "+age);
		System.out.println("College : "+clg);
		System.out.println("CGPA : "+cgpa);		
	}
}
