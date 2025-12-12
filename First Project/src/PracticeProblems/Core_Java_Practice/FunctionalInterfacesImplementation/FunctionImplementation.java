package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.Function;

//class isEven implements Function<Integer, Boolean> {
//    @Override
//    public Boolean apply(Integer num) {
//        return num%2==0;
//    }
//}

public class FunctionImplementation {
    public static void main(String[] args) {
//        isEven check1=new isEven();
//        System.out.println(check1.apply(21));

        Function<Integer,Boolean> isEven=x->x%2==0;
        System.out.println(isEven.apply(2));
        Function<Boolean,Integer> checkBoolean=x->x?1:0;
        System.out.println(checkBoolean.apply(true));
        System.out.println(isEven.andThen(checkBoolean).apply(2));
        System.out.println(checkBoolean.andThen(isEven).apply(true)); // --->Both are same
        System.out.println(isEven.compose(checkBoolean).apply(true)); // --->Both are same
    }
}
