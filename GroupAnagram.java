import java.util.*;
class GroupAnagram {
    public static void main(String[] args){
        String[] str = {"eat","tea","tan","ate","nat","bat"};
        HashMap<String , List<String>> map = new HashMap<>();
        for(int i =0 ; i<str.length; i++){
            char[] ch = str[i].toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);
            if(map.containsKey(key)){
                map.get(key).add(str[i]);
            }
            else {
                List<String> list = new ArrayList<>();
                list.add(str[i]);
                map.put(key,list);
            }
        }
        System.out.println(map);
    }
}