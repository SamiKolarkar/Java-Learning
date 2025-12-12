package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.Arrays;
import java.util.List;

public class MethodReference {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("A","B","C");
        list.forEach((x)-> System.out.print(x+" "));
        System.out.println();

        // Method Reference
//         ----------------
//         ->Working:Instructs that goto System.out and use its method
//           print to perform action for each element
        list.forEach(System.out::print);
    }
}
