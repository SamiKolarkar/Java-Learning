package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryOperatorAndBinaryOperator {
    public static void main(String[] args) {
        UnaryOperator<Integer> getSquare=(x)->(int)Math.pow(x,2);
        //Same as below,
        //Function<Integer,Integer> getSquare=(x)->(int)Math.pow(x,2);
        System.out.println(getSquare.apply(2));

        BinaryOperator<Integer> getSquarePlusNum=(x,y)->(int)Math.pow(x,2)+y;
        //Same as below,
        //BiFunction<Integer,Integer,Integer> getSquarePlusNum=(x,y)->(int)Math.pow(x,2)+y;
        System.out.println(getSquarePlusNum.apply(2,1));
    }
}
