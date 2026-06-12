package Strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class GroupAnagrams {
    public static void main(String[] args) {
        // array of string
        String[] strs = {"eat","tea","tan","ate","nat","bat"};
        // create hashmap
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        // loop through each word
        for(String word : strs) {
            //convert  word into char array "eat" : ['e','a','t']
            char[] arr = word.toCharArray();

            //sort char ['a','e','t']
            Arrays.sort(arr);

            //convert back to string "aet"
            String key = new String(arr);

            //If key is not already present,create a new empty ArrayList.
            map.putIfAbsent(key, new ArrayList<>());

            //Adds original word into corresponding group. 
            map.get(key).add(word);
        }

        System.out.println(map.values());
    }
}
