package PracticeProblems.Core_Java_Practice.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperationsImplementation {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Ram", "Sham", "Abhishek", "Akash");

        //1.Filter Operation
        long res = list.stream().filter(x -> x.startsWith("A")).count();
        System.out.println(res);

        //2.Map Operation
        Stream<String> lowerCase = list.stream().map(x -> x.toLowerCase());
        System.out.println(lowerCase.toList());

        //3.Sorted Operation
        Stream<String> sortedStream1 = list.stream().sorted();
        Stream<String> sortedStream2 = list.stream().sorted((a, b) -> b.length() - a.length());
        System.out.println(sortedStream1.toList());
        System.out.println(sortedStream2.toList());

        //4.Distinct Operation
        Stream<String> streamStartsWithA = list.stream().filter(x -> x.startsWith("A")).distinct();
        System.out.println(streamStartsWithA.toList());

        //5.Limit Operation
        Stream<Integer> first100Num = Stream.iterate(1, x -> x + 1).limit(100);
        System.out.println(first100Num.toList());

        //6.Skip Operation
        Stream<Integer> skipFirstnNos = Stream.iterate(1, x -> x + 1).skip(10).limit(100);
        System.out.println(skipFirstnNos.toList());
    }
}