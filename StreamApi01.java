package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamApi01 {
    public static void main(String[] args) {


//        List<Integer> arr = Arrays.asList(10, 11, 12, 13, 14, 16, 29, 20);
//        List<Integer> newList = arr.stream().filter(x -> x%2==0).collect(Collectors.toList());
//        System.out.println(newList);


//        List<Integer> arr = Arrays.asList(10, 11, 12, 14, 16, 29, 20);
//        List<Integer> newList = arr.stream().map(x -> x * 2).collect(Collectors.toList());
//        System.out.println(newList);
//
//
//        List<String> str = Arrays.asList("mike", "adam", "sam", "stalin");
//        List<String> strings = str.stream().filter(x -> x.startsWith("s")).collect(Collectors.toList());
//        System.out.println(strings);
//
//        List<String> strings1 = str.stream().map(x -> x.toUpperCase(Locale.ROOT)).collect(Collectors.toList());
//        System.out.println(strings1);
//
//        List<String> strings2 = str.stream().filter(x -> x.length() <= 3).collect(Collectors.toList());
//        System.out.println("3 letter String: "+strings2);

//        List<String> str1 = Arrays.asList("mike", "adam", "sam", "stalin", "sam", "stalin");
//        List<String> strings3 = str1.stream().distinct().sorted().collect(Collectors.toList());
//        System.out.println(strings3);


//        List<String> str = Arrays.asList(null, "adam", null, "stalin");
//        List<String> collect = str.stream().filter(x -> x!= null).collect(Collectors.toList());
//        System.out.println(collect);


//        List<Integer> data = Arrays.asList(110, 111, 113, 114, 116, 116, 117);
//        List<Integer> collect = data.stream().sorted().filter(x -> x%2 == 0).distinct().collect(Collectors.toList()); // distinct() is using for remove duplicate numbers
//        System.out.println(collect);


        System.out.println("StreamApi01");



    }
}
