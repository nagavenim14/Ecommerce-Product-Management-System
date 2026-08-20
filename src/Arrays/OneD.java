package Arrays;

import java.util.Scanner;

public class OneD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the array: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		 
		
		System.out.print("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i]=sc.nextInt();
			System.out.println(arr[i]);
		}
		
			System.out.println("enter target element");
			int m=sc.nextInt();
			
			boolean isFound = false;
			
		//	if(arr[i]==m) {
		//		int m=sc.nextInt();
		//		break;
			//}
	
		
		for(int i =0;i<arr.length;i++)
		{
			if(arr[i] == m) {
				isFound =true;
				break;
			}
		}  
		if(isFound == true) {
			System.out.println("element is found");
		}else {
			System.out.println("element is not found");
		}
	}

}
