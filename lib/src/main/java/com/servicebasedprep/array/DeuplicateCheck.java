package com.servicebasedprep.array;

public class DeuplicateCheck {
	
	public static void main(String[] args) {
		
		 int [] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 1};
		 int duplicate = -1; 
		 boolean found = false;
		 for (int i = 0; i < arr.length; i++) {
			 for (int j = i + 1; j < arr.length; j++) {
				 if (arr[j] == arr[i]) {
					 duplicate = arr[i];
					 found = true;
					 break;
				 }
			 }
			 if (found) break;
		 }
		 if (found) {
			 System.out.println("Duplicate element is : " + duplicate);
		 } else {
			 System.out.println("No duplicate element found.");
		 }
	}

}
