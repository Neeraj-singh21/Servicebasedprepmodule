package com.servicebasedprep.array;
//Reverse an array in-place without extra space.
public class ReverseArrays {
	
	public static void main(String[] args) {
		int [] arr= {23,4,5,6,7,8,9,10,11};
		int  started=0;
		int ended= arr.length-1;
		
		while(started<ended) {
			int temp =arr[started];
			arr[started]=arr[ended];
			arr[ended]=temp;
			started++;
			ended--;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(","+arr[i]);
		}
		
	}

}
