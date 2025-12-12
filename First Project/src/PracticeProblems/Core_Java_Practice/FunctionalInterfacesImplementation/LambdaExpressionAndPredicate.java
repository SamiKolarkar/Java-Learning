package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.Predicate;

@FunctionalInterface
interface MyPractice2 {
    int sum(int a,int b);
}

public class LambdaExpressionAndPredicate {
    public static void main(String[] args) throws Exception{
        MyPractice2 p1=(a,b)->a+b;
        System.out.println(p1.sum(2,5));

        Predicate<Integer> isEven=(x)->x%2==0;
        System.out.println(isEven.test(2));
    }
}
