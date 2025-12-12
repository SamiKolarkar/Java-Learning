package PracticeProblems.Core_Java_Practice.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOperationsImplementation {
    public static void main(String[] args) {
        //1. collect
        List<String> list1 = Arrays.asList("Ram", "Sham", "Abhishek", "Akash");
        Stream<String> collectStream=list1.stream().filter(x->x.startsWith("A"));
        System.out.println(collectStream.collect(Collectors.toList()));
        System.out.println(list1.stream().filter(x->x.startsWith("A")).toList());

        //2. reduce
        List<Integer> list2=Arrays.asList(1,325,3,2,23);
        Optional<Integer> sum=list2.stream().reduce((x, y)->x+y);
        System.out.println(">Sum is : "+sum.get());

        //3. forEach
        list2.stream().forEach(x->System.out.println(x));
        list2.stream().forEach(System.out::print);
        System.out.println();

        //4. count, max, min, average
        Long count=list1.stream().filter(x->x.startsWith("A")).count();
        Optional<String> max=list1.stream().max((x, y)->y.length()-x.length());
        Optional<String> min=list1.stream().min((x,y)->y.length()-x.length());
        System.out.println(">Count : "+count+", Max : "+max.get()+", Min : "+min.get());

        //5. anyMatch, allMatch, noneMatch
        Boolean anyMatchFound=list1.stream().anyMatch((x)->x.length()>5);
        Boolean allMatchFound=list1.stream().allMatch((x)->x.length()>1);
        Boolean noneMatchFound=list1.stream().noneMatch((x)->x.length()>10);
        System.out.println(">Any match : "+anyMatchFound+", All match : "+allMatchFound+", None match : "+noneMatchFound);

        //6.findFirst, findAny
    }
}
