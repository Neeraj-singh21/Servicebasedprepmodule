package com.servicebasedprep.array;

public class UnsrotedElement {
    public static void main(String[] args) {
        int[] arr = {9, 8, 7, 6, 56, 4, 3, 2};
        
        
        boolean isAscending = arr[0] < arr[1]; 
        
        for (int i = 0; i < arr.length - 1; i++) {
            
            if (isAscending ? arr[i] > arr[i+1] : arr[i] < arr[i+1]) {
                System.out.println("Array is unsorted at index: "+ arr[++ i]);
                break;
            }
        }
    }
}
