package com.servicebasedprep.array;

import java.util.Scanner;

public class RotateArray {

	
	public static void main(String[] args) {
		
		int [] arr= {1,2,3,4,5,6,7};
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the rotation side{left or right} ");
		String side = sc.next();
		System.out.println("Enter the rotaiton count: ");
		int k= sc.nextInt();
		int temp=0;
		
		k= k% arr.length;
		
		if (side.equalsIgnoreCase("left")) {
			for(int i=0;i<k;i++) {
				 temp=arr[0];
				for(int j=0;j<arr.length-1;j++) {
					arr[j]=arr[j+1];
				}
				arr[arr.length-1]=temp;
			}
		}
		else if(side.equalsIgnoreCase("right")) {
	   for(int i=0;i<k;i++) {
		   temp= arr[arr.length-1];
		   for(int j=arr.length-1;j>0;j--) {
			   arr[j]=arr[j-1];
		   }
		   
		   arr[0]=temp;
	   }
		}else {
			System.out.println("sahi side dal bro");
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+",");
		}
	}
}
