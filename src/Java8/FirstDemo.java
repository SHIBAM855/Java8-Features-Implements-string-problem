package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FirstDemo {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,32,12,43);

//        for(int i=0;i<list.size();i++){
//            System.out.println(list.get(i));
//        }
//        for(int i:list){
//            System.out.println(i);
//        }
//        list.forEach(i-> System.out.println(i));

        ///Stream
        List<Integer> list1 = Arrays.asList(12, 32, 3, 1, 2,25);

        List<Integer> list2 = list1.stream().filter(i -> i % 2 == 0).toList();

        List<Double> list3 = list1.stream().map(i -> Math.sqrt(i)).toList();

        System.out.println(list3);
    }
}
