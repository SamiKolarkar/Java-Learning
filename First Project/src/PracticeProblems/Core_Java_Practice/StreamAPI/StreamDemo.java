package PracticeProblems.Core_Java_Practice.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {
        //Creating Stream
        List<Integer> list= Arrays.asList(1,3,2,4,1);
        Stream<Integer> listStream=list.stream();

        Integer[] arr={3,4,2,4,41,3};
        Stream<Integer> arrStream=Arrays.stream(arr);

        Stream<Integer> infiniteStream1=Stream.of(12,23);
        Stream<Integer> infiniteStream2=Stream.generate(()->1);
        Stream<Integer> infiniteStream3=Stream.iterate(1,x->x+1);
    }
}
