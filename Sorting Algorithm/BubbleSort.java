import java.util.*;
class BubbleSort{
    public static void main(String[] args) {
        int [] arr = { 10,31,15,87,32,41 };
        for(int i= 0 ; i<arr.length -1 ; i++){
            boolean swapped = false;
            for(int j = 0 ; j<arr.length - i -1 ; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
                swapped = true;
            }
        }
        if (!swapped) {
            break;
        }
        System.out.println(Arrays.toString(arr));
    }
}