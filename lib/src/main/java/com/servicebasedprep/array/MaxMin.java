package com.servicebasedprep.array;

import java.util.Scanner;

public class MaxMin {
	
	public static void main(String [] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int size=0;
		
		while(true) {
			
			System.out.print("Array ki aukat set kare :  ");
			size = sc.nextInt();
			if(size>0) {
				break;
			}
			else {
				System.out.println("apni apni nahi (0) dost Array ki aukat : ");
			}
		}
		
		int [] arr= new int[size];
		System.out.println("bahut badiya londe ab array ki element dal : ");
		
		for(int i=0;i<size;i++) {
			System.out.println("dalte ja ek k bad ek : ");
			arr[i]= sc.nextInt();
		}
		
		int max = arr[0];
		int min = arr[0];
		
		for(int i=0;i<size;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
			if(arr[i]<min) {
				min=arr[i];
			}
			
		}
		
		System.out.println("Array ka max element : "+max);
		System.out.println("Array ka min element : "+min);
		System.out.println("sikh gaya londe");
		sc.close();
	}
	

}
