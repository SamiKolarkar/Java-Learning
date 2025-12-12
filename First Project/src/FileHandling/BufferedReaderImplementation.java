package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;

public class BufferedReaderImplementation {
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new FileReader("NewPW.txt"));
        String s=br.readLine();
        while (s!=null) {
            System.out.println(s);
            s=br.readLine();
        }
    }
}
