package FileHandling;

import java.io.File;
import java.io.FileReader;

public class ReadingFileUsingFileReaderClass {
    public static void main(String[] args) throws Exception {
        File f2=new File("PW2.txt");

        // FileReader Class reads data character by character
        FileReader fr=new FileReader(f2);
        // To read data byte by byte
//        int i=fr.read();
//        while (i!=-1) {
//            System.out.print(i+"-----> ");
//            System.out.println((char)i);
//            i=fr.read();
//        }

        // To read large characters in file
        // We use character array so that all the characters are stored at once in the array
        // This reduces the need to call read method again and again
        char[] ch=new char[(int)f2.length()];  // ---->This method gives the length of the file (means the total characters in the file)
        fr.read(ch);
        for (char data:ch) System.out.print(data);
        // No need to convert the int ascii value to character , direct character is stored
    }
}
