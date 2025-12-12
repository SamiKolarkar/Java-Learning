package JavaPOE;

import java.io.*;
import java.util.ArrayList;

class Student2 implements Serializable {
    String name;
    int age;

    public Student2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student2{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
public class Practice3 {
    public static void main(String[] args) {
        try {
//            ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:\\First Project\\src\\JavaPOE\\Output.txt"));
//            Student2 s1=new Student2("a",10);
//            Student2 s2=new Student2("b",20);
//            Student2 s3=new Student2("c",30);
//            ArrayList<Student2> s=new ArrayList<>();
//            s.add(s1);s.add(s2);s.add(s3);
//            System.out.println(s);
//            for (Student2 obj:s) oos.writeObject(obj);
//            oos.close();
            ObjectInputStream ois=new ObjectInputStream(new FileInputStream("D:\\First Project\\src\\JavaPOE\\Output.txt"));
            Object o=(Student2)ois.readObject();
            System.out.println(o);
            ois.close();
        } catch (Exception e) {
            System.out.println(">Invalid Operaton.");
        }
    }
}