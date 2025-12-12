package JavaPOE;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class TextEditorFeature {
    public static void main(String[] args) {
        try {
            BufferedReader br=new BufferedReader(new FileReader("D:/First Project/src/JavaPOE/input.txt"));
            System.out.println(">Enter the word to be replaced : ");
            Scanner sc=new Scanner(System.in);
            String oldWord=sc.nextLine();
            System.out.println(">Enter the new word : ");
            String newWord=sc.nextLine();
            String line= br.readLine();
            ArrayList<String> arr=new ArrayList<>();
            while (line!=null) {
                String newLine=line.replace(oldWord,newWord);
                arr.add(newLine);
                line= br.readLine();
            }
            BufferedWriter bw=new BufferedWriter(new FileWriter("D:/First Project/src/JavaPOE/input.txt"));
            int i=0;
            for (String ele:arr) {
                bw.write(ele);
                if (i<arr.size()-1) bw.newLine(); i++;
            }
            br.close();
            bw.close();
            System.out.println(">Editing Done!");
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
    }
}
