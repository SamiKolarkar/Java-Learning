package JavaPOE;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Random;

public class GeneratingRandomWeather {
    public static void main(String[] args) {
        try {
            BufferedWriter bw=new BufferedWriter(new FileWriter("D:/First Project/src/JavaPOE/output.csv"));
            for (int i=0;i<1000;i++) {
                String s="Solapur,";
                Random r1=new Random();
                float randVal=(float) r1.nextDouble(25.0);
                float min=randVal;
                float max=randVal+20;
                if (min>=max) max+=10;
                s+=(min+","+max);
                bw.write(s);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
    }
}
