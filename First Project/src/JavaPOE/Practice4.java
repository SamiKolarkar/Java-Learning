package JavaPOE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class MyClass1 implements Comparable<MyClass1>{
    String name;
    int age;

    public MyClass1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "MyClass1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(MyClass1 o) {
        if (this.age>o.age) return 0;
        else return -1;
    }
}

class Compare implements Comparator<MyClass1>{
    public int compare(MyClass1 o1, MyClass1 o2) {
        if (o1.age>o2.age) return 0;
        else return -1;
    }
}
public class Practice4 {
    public static void main(String[] args) {
        MyClass1 s1=new MyClass1("a",19);
        MyClass1 s2=new MyClass1("b",20);
        ArrayList<MyClass1> arr=new ArrayList<>();
        arr.add(s2);arr.add(s1);
        System.out.println(arr);
//        Collections.sort(arr);
        Compare c=new Compare();
        Collections.sort(arr,c);
        System.out.println(arr);
    }
}
