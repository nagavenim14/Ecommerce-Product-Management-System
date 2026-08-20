package Arrays;
import java.util.Scanner;
public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);		
		System.out.println("Enter size of the array");
		int n=sc.nextInt();
		int target=0;
		int arr[]=new int[n];
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
			System.out.println(arr[i]);
		}
		
		System.out.println("enter target element");
		int m=sc.nextInt();
		
		for(int i=0 ;i<arr.length;i++) {
			if(arr[i]==m) {
				target=m;
			}
		}
		
		if(target==m) {
			System.out.println("element is found");
		}else {
			System.out.println("elements is not found");
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	System.out.println("enter the size of an array");
//	int n=sc.nextInt();
//	int[] arr=new int[n];
//	arr[0]=25;
//	arr[1]=52;
//	arr[2]=54;
//	for(int i=0;i<arr.length;i++) {
//		System.out.println(arr[i]);
//	}

}
