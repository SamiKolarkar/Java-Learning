package collection;

import java.util.ArrayList;
import java.util.Collections;

class Box implements Comparable<Box>{
    int typeNumber;
    int numberOfUnits;
    public Box(int tn,int nou) {
        this.typeNumber=tn;
        this.numberOfUnits=nou;
    }

    @Override
    public int compareTo(Box temp) {
        if (this.numberOfUnits<temp.numberOfUnits) return -1;
        else return 1;
    }

    @Override
    public String toString() {
        return "Box{" +
                "typeNumber=" + typeNumber +
                ", numberOfUnits=" + numberOfUnits +
                '}';
    }
}

public class Example {
    public static void main(String[] args) {
        int[][] arr={{1,2},{2,3},{3,1}};
        int truckSize=4;
        ArrayList<Box> temp=new ArrayList<>();
        for (int i=0;i<arr.length;i++) {
            Box b1=new Box(arr[i][0],arr[i][1]);
            temp.add(b1);
        }
        System.out.println(temp);
        Collections.sort(temp);
        System.out.println(temp);
        int total=0;
        for (Box ele:temp) {
            if (ele.typeNumber<=truckSize) {
                truckSize-=ele.typeNumber;
                total+=(ele.typeNumber*ele.numberOfUnits);
            } else if (truckSize!=0) {
                total+=(truckSize*ele.numberOfUnits);
                truckSize--;
            }
        }
        System.out.println(total);
    }
}
