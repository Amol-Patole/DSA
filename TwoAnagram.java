import java.util.*;
class Main{
    public static void main(String[] args){
    String s = "Listen";
    String t = "Silent";
    HashMap<Character , Integer> map = new HashMap<>();

        s = s.toLowerCase();
        t = t.toLowerCase();

    for(int i = 0; i<s.length(); i++){
        char ch = s.charAt(i);String s = "Listen";
    String t = "Silent";
        map.put(ch,map.getOrDefault(ch,0)+1);
    }
    System.out.println(map);

    for(int i =0 ; i<t.length(); i++){
        char th = t.charAt(i);
        if (!map.containsKey(th)) {
            System.out.println("It is not an anagram");
            return;
        }
            map.put(th , map.getOrDefault(th,0)-1);

        if(map.get(th) == 0){
            map.remove(th);
        }
    }
    if(map.isEmpty()){
        System.out.println("It is anagram");
    }
    else{
        System.out.println("It is not a anagram");
    }
    }
}