package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class BufferedWriterImplementation {
    public static void main(String[] args) throws Exception {
        FileWriter fr=new FileWriter("NewPW.txt");

        // The BufferedWrite acts as a pump that waits to fetch all the
        // at once and increases speed of the task.
        // It is necessary to close (or) flush the bw and fw

//        BufferedWriter bw=new BufferedWriter(fr);
        //               (Or)
        BufferedWriter bw=new BufferedWriter(new FileWriter("NewPW.txt"));
        bw.write("I am learning File Handling in Java.");
        bw.newLine();
        char[] ch={'p','w','s','j'};
        bw.write(ch);
        bw.close();
    }
}
