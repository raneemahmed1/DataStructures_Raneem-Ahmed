package assignment_1;

public class ArrayOperations {

    // Q1 – Clone Array
    public static int[] cloneArray(int[] arr){
        return arr.clone();
    }

    // Q3 – Remove Specific Element
    public static int[] removeElement(int[] arr, int value){
        int count = 0;
        for(int num : arr){
            if(num == value) count++;
        }
        int[] newArr = new int[arr.length - count];
        int j = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != value){
                newArr[j++] = arr[i];
            }
        }
        return newArr;
    }
}