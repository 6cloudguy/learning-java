import java.util.*;
public class ar{
    public static void main(String as[]){
        Scanner sc=new Scanner(System.in);
        int avg,sum,i,max,min;int ar[]=new int[10];
        System.out.println("Enter 10 nos");
        ar[0]=sc.nextInt();
        min=max=sum=ar[0];
        for(i=1;i<10;i++){
            ar[i]=sc.nextInt();
            sum+=ar[i];
            if(ar[i]>max){
                max=ar[i];
            }else if(ar[i]<min){
                min=ar[i];
            }
        }
        avg=sum/10;
        System.out.print("ARR = ");
        for(int x:ar){
            System.out.print(x+" ");
        }
        System.out.println("\nSum="+sum);
        System.out.println("Avg="+avg);
        System.out.println("Max="+max);
        System.out.println("Min="+min);
    }
}