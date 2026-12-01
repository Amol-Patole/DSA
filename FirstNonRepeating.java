//Find the first non-repeating character in a string.
import java.util.*;
class Main{
    public static void main(String[] args){
        HashMap<Character , Integer> map = new HashMap<>();
        String str = "programmp";
        for(int i=0 ; i<str.length(); i++){
            char ch = str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);
        for(int i =0 ; i<str.length() ; i++){
            char ch = str.charAt(i);
                if(map.get(ch) == 1){
                    System.out.println("First non repeat character is "+ch);
                    break;
                }
            }
        }
    }
