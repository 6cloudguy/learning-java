import java.util.*;
public class Mat{
    public static void main(String as[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a 3x3 matrix");
        int a[][]=new int[3][3];int b[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter next 3x3 matrix");
        for(int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                a[i][j]=a[i][j]+sc.nextInt();
            }
        }
        System.out.println("\nSum:");
        for(int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}