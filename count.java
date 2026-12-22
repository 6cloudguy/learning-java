import java.util.*;
public class count{
    public static void main(String as[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your string: ");
        String s=sc.nextLine();
        int n=s.length();
        char ar[] = new char[n];
        int c[]=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(s.charAt(i)==ar[j]){
                    c[j]++;break;
                }else if(ar[j]=='\u0000'){
                    ar[j]=s.charAt(i);
                    c[j]=1;
                    break;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(c[i]!=0){
                System.out.println(ar[i]+" : "+c[i]);
            }
        }
    }
}