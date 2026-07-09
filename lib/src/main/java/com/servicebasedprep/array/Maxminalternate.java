package com.servicebasedprep.array;

import java.util.Arrays;
import java.util.Scanner;

public class Maxminalternate {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int size=0;
		while(true) {
			System.out.println("Array ke aukat set kare : ");
			size=sc.nextInt();
			if(size>0) {
				break;
			}else {
				System.out.println(" Hamne array ki aukat puchi apki ("+size+") nahi ");
			}
		}
			int [] arr= new int[size];
			System.out.println("bahut badiya londe ab array ki element dal : ");
			for(int i =0;i<size;i++) {
				System.out.println("ane do :-");
				arr[i]=sc.nextInt();
			}
		
		
		int max= Arrays.stream(arr).max().getAsInt();
		int min= Arrays.stream(arr).min().getAsInt();
		System.out.println("Array ka max element : "+max);
		System.out.println("Array ka Min element : "+min);
		sc.close();
	}
	
	}



