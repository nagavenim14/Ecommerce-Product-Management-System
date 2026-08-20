package Arrays;

import java.util.Scanner;

public class lar_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter size of an array: ");
		int size=sc.nextInt();
		//array declaration
		int[] arr=new int[size];
		
		//taking input to an array
		System.out.println("enter elements in an array");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		//number of elements in an array
		System.out.println("the elements in an array is: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		int lar_ele=arr[0];
		int sma_ele=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>lar_ele) {
				lar_ele=arr[i];
			}
			if(arr[i]<sma_ele) {
				sma_ele=arr[i];
			}
		}
		System.out.println("largest element: "+lar_ele);
		System.out.println("smallest elemenrt: "+sma_ele);
	}

}
