import java.util.*;
class SelectionSort{
    public static void main(String[] args){
        int []  numbers = {10,54,23,21,15};
        for(int i =0 ; i<numbers.length ; i++){
            int minIndex = i;
            for(int j = i+1 ; j<numbers.length ; j++){
                if(numbers[j] < numbers[minIndex]){
                    minIndex = j;
                }
            }
            int temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
        }
        System.out.println(Arrays.toString(numbers));
    }
}