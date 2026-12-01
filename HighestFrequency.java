import java.util.*;
class Main{
    public static void main(String[] args){
        String str = "heellloe";
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            map.put(ch , map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);
        int max = 0;
        for(int value : map.values()){
            if(value > max){
                max = value;
            }
        }
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(map.get(ch)==max){
                System.out.println("The character with highest frequency is " + ch + " with count " + max);
                map.put(ch,0);
            }
        }
    }
}