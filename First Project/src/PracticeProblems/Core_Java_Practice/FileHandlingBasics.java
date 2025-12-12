package PracticeProblems.Core_Java_Practice;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileHandlingBasics {
    public static void main(String[] args) {
        File f1=new File("/home/sami/Temp");
        System.out.println(f1.length());
        try {
            FileReader fr=new FileReader(f1);
            int temp=fr.read();
            while (temp!=-1) {
                System.out.print((char)temp);
                temp=fr.read();
            }
            fr.close();
            FileWriter fw=new FileWriter(f1,true);
            String write="This is an example implementation.";
//            for (char ch:write.toCharArray()) {
//                fw.write((int)ch);
//            }
            fw.append(write);
            fw.close();
            BufferedReader br=new BufferedReader(new FileReader(f1));
            temp=br.read();
            while (temp!=-1) {
                System.out.print((char)temp);
                temp=br.read();
            }
            br.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
