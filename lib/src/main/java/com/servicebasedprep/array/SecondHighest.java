package com.servicebasedprep.array;

//Find the second largest element in an array — without sorting.
public class SecondHighest {
	public static void main(String[] args) {

		int[] arr = { 10, 40, 30 };

		int largest = 0;
		int secondLargest = 0;
		
		for(int i = 0 ; i<arr.length;i++) {
			if(arr[i]>largest) {
				secondLargest = largest;
                largest = arr[i];
			}
			
		}
		System.out.println("Second largest element is : "+secondLargest);

	}
}