package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileClass {
    public static void main(String[] args) throws IOException {
        File f1=new File("PW.txt");
        System.out.println(f1.exists());
        f1.createNewFile();
        System.out.println(f1.exists());

        File d1=new File("PW1.txt");
        d1.mkdir();
        System.out.println(d1.isDirectory());

        File f2=new File(d1,"PWSkills.txt");
        f2.createNewFile();
        System.out.println(f2.exists());

        // Returns a list of the contents name present within the directory
        String[] s=d1.list();
        for (String name:s) System.out.println(name);
    }
}
