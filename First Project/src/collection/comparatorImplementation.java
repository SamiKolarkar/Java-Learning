package collection;

// Recommended only when the provided object's class is 'Accessible' and 'Modifiable'
// It has a method 'compare()' , it takes two argument objects

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student {
    int rollNo;
    String name;
    double percentage;

    public Student(int rollNo, String name, double percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", percentage=" + percentage +
                '}';
    }
}

//class Com implements Comparator<Student> {
//    public int compare(Student a,Student b) {
//        if (a.percentage> b.percentage) return -1;
//        else if (a.percentage< b.percentage) return 1;
//        else return 0;
//    }
//}
public class comparatorImplementation {
    public static void main(String[] args) {
        Student s1=new Student(3,"A",90);
        Student s2=new Student(1,"B",99);
        Student s3=new Student(2,"C",91);
        ArrayList<Student> arr=new ArrayList<>();
        arr.add(s1);arr.add(s2);arr.add(s3);
        System.out.println(arr);
//        Com c=new Com();
        //   (OR)
        Collections.sort(arr,Comparator.comparing(s->s.percentage));
        System.out.println(arr);
    }
}
