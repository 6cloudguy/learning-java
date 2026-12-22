public class Loops{
	public static void main(String as[]){
		int i,arr[]={1,5,2,4,6,8,3,2,9,7,22};
		System.out.println("normal for loop: ");
		for(i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
		
		System.out.println("\n\nAdvanced for loop: ");
		for(int j : arr){
			System.out.print(j+" ");
		}
	}
}
