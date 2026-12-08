import java.util.*;
class InsertionSort{
    public static void main(String[] args){
        int[] arr = {21,10,43,12,53,111};
        for(int i =1 ; i < arr.length ;i++){
            int key = arr[i];
            int j = i - 1;
            while(j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;

        }
        System.out.println(Arrays.toString(arr));
    }
}