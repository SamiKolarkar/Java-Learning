package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class BiFunction_BiPredicate_BiConsumer {
    public static void main(String[] args) {
        BiPredicate<Integer,Integer> isSquare=(x,y) -> x/y==y;
        BiFunction<Integer,Integer,Boolean> isPower=(x, y)->{
            while (x!=y) {
                if (x<y) return false;
                x/=y;
            }
            return true;
        };
        BiConsumer<Integer,Integer> printPower=(x,y)-> System.out.println(Math.pow(y,x));
    }
}
