package Java8;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class HighestLengthOfString {
    public static void main(String[] args) {
        String str="I Am Learning Stream API";

//      String []words=str.split(" ");
//      LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
//      for(String word:words){
//          map.put(word,word.length());
//      }
//      int value=0;String word=null;
//        for(String st:map.keySet()){
//            if(value<=map.get(st)){
//                value=map.get(st);
//                word=st;
//            }
//        }

        //System.out.println(word+" "+value);

        String ans= Arrays.stream(str.split(" "))
                .max(Comparator.comparing(String::length)).get();
        System.out.println(ans);
    }
}
