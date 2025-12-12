package collection;

import java.util.ArrayList;
import java.util.Collections;

class Student1 implements Comparable<Student1> {
    int rollNo;
    String name;
    double percentage;

    public Student1(int rollNo, String name, double percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "Student1{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", percentage=" + percentage +
                '}';
    }

    @Override
    public int compareTo(Student1 s) {
        if (this.percentage> s.percentage) return -1;
        else if (this.percentage< s.percentage) return 1;
        else return 0;
    }
}

public class comparableImplementation {
    public static void main(String[] args) {
        Student1 s1=new Student1(3,"A",90);
        Student1 s2=new Student1(1,"B",99);
        Student1 s3=new Student1(2,"C",91);
        ArrayList arr=new ArrayList();
        arr.add(s1);arr.add(s2);arr.add(s3);
        System.out.println(arr);
        Collections.sort(arr);
        System.out.println(arr);
    }
}
