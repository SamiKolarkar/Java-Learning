package ExceptionHandling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CheckedAndUncheckedException {
    public static void main(String[] args) {
        //Unchecked Exception------>Checked at RunTime
        int result=7/0;
        System.out.println(result);

        //Checked Exception------->Checked at CompileTime
        BufferedReader br= null;
        try {
            br = new BufferedReader(new InputStreamReader(System.in));
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
        try {
            String str= br.readLine();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
