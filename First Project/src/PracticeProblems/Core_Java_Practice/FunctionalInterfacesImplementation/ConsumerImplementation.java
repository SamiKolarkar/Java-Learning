package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.Consumer;

public class ConsumerImplementation {
    public static void main(String[] args) {
        Consumer<Integer> consume1=(x)->System.out.println(x.hashCode());
        //consume1.accept(1);
        Consumer<Object> consumer2=o-> System.out.println(o.hashCode());
        consume1.andThen(consumer2).accept(21);
    }
}
