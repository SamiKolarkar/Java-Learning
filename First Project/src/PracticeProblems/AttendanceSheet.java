package PracticeProblems;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Random;

public class AttendanceSheet {
    public static String sequence() {
        return "";
    }
    public static void main(String[] args) {
        try {
            BufferedWriter bw=new BufferedWriter(new FileWriter("PracticeProblems.AttendanceSheet.csv"));
            for (int i=0;i<70;i++) {
                String Line="";
                Line=sequence();
                bw.write(Line);
            }
        } catch (Exception e) {
            System.out.println(">Exception occurred : "+e);
        }
        Random r=new Random();
        r.ints(1,50);
    }
}