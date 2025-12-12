package IteratorPractice;
import java.util.*;
class Student {
    String name;
    int rollNo;
    public Student(String name,int rollNo) {
        this.name=name;
        this.rollNo=rollNo;
    }
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo=" + rollNo +
                '}';
    }
}
public class Practice {
    public static void main(String[] args) {
        ArrayList<Student> arr=new ArrayList<>();
        Student s1=new Student("Sham",12);
        Student s2=new Student("Miller",32);
        Student s3=new Student("David",24);
        arr.add(s1);arr.add(s2);arr.add(s3);
        System.out.println(arr);
        Iterator it=arr.iterator();
        while (it.hasNext()) {
            Student temp=(Student)it.next();
            System.out.println(temp.name);
        }
    }
}
