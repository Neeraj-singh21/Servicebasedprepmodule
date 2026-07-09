package com.servicebasedprep.array;

public class DeuplicateCheck {
	
	public static void main(String[] args) {
		
		 int [] arr= {1,2,3,4,5,6,7,8,9,1};
		 int duplicate=0; 
		 int count=0;
		 for(int i=0; i<arr.length;i++) {
			 for(int j =0; j<arr.length;j++) {
				 if(arr[j]==arr[i]) {
					
					 duplicate=arr[j];
					 break;
					 
				 }
				
			 }
			 
		 }
		 System.out.println("Duplicate element is : "+duplicate );
	}

}
