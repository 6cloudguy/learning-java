public class revar{
    public static void main(String as[]){
        int i,ar[]={1,2,3,4,5,6};
        for(i=0;i<ar.length/2;i++){
            ar[ar.length-i-1]=ar[i]^ar[ar.length-i-1];
            ar[i]=ar[i]^ar[ar.length-i-1];
            ar[ar.length-i-1]=ar[i]^ar[ar.length-i-1];
            System.out.print(ar[i]+" ");
        }    
        for(i=ar.length/2;i<ar.length;i++){
            System.out.print(ar[i]+" ");
        }

    }
}