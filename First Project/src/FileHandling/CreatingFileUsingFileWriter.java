package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class CreatingFileUsingFileWriter {
    public static void main(String[] args) {
        try {
//            File f=new File("PW2.txt");
//            System.out.println(f.exists());
//            FileWriter fw=new FileWriter(f);
//            System.out.println(f.exists());

//                        (OR)

            FileWriter fw=new FileWriter("PW2.txt");
            fw.write("I am learning Java.");
            //fw.close();
//                         (OR)
            fw.flush();
//            File f=new File("PW2.txt");
//            System.out.println(f.exists());
//
//            BufferedReader br=new BufferedReader(new FileReader("PW2.txt"));
//            System.out.println(br.readLine());

            FileReader fr=new FileReader("PW2.txt");
            System.out.println(fr.read());
            while (fr.read()!=-1) System.out.println(fr.read());
        } catch (Exception e) {
            System.out.println(">Invalid Operation : "+e);
        }
    }
}