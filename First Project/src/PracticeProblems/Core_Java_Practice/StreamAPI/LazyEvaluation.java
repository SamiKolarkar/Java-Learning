package PracticeProblems.Core_Java_Practice.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LazyEvaluation {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Ram", "Sham", "Abhishek", "Akash");
        Stream<String> listStream1 = list.stream().filter(x->{
            System.out.println(">Filtering : "+x);
            return x.startsWith("A");
        });
        System.out.println(listStream1);
    }
}
