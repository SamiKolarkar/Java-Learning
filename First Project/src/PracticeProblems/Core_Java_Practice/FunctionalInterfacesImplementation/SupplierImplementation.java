package PracticeProblems.Core_Java_Practice.FunctionalInterfacesImplementation;

import java.util.function.Supplier;

public class SupplierImplementation {
    public static void main(String[] args) {
        Supplier<String> supplier=()->"Hello World";
        System.out.println(supplier.get());
    }
}
