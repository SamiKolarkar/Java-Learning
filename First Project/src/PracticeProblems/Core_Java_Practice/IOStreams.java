package PracticeProblems.Core_Java_Practice;

import java.io.*;

class MyPractice implements Serializable{
    private String topic;

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    @Override
    public String toString() {
        return "MyPractice/topic:"+this.topic;
    }
}

public class IOStreams {
    public static void main(String[] args) {
        int age=19;
        try {
            BufferedWriter bw=new BufferedWriter(new FileWriter("/home/sami/Temp",true));
            bw.write("Age is : ");
            bw.close();

            DataOutputStream dos=new DataOutputStream(new FileOutputStream("/home/sami/Temp",true));
            dos.write(age);
            dos.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("/home/sami/Temp2"));
            MyPractice m1=new MyPractice();
            m1.setTopic("Object Input & Output Streams");
            oos.writeObject(m1);
            oos.close();
            ObjectInputStream ois=new ObjectInputStream(new FileInputStream("/home/sami/Temp2"));
            MyPractice m2=(MyPractice)ois.readObject();
            System.out.println(m2);
            ois.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
