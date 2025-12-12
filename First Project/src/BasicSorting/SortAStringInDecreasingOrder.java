package BasicSorting;

import java.util.ArrayList;

public class SortAStringInDecreasingOrder {
    public static ArrayList<String> split(String s) {
        ArrayList<String> arr=new ArrayList<>();
        int i=0,j=0;
        while (j<s.length()) {
            if (s.charAt(j)!=' ') j++;
            else {
                arr.add(s.substring(i,j));
                j++;i=j;
            }
        }
        arr.add(s.substring(i,j));
        return arr;
    }
    public static void main(String[] args) {
        String s="Even 78 Bob 99 Suzy 88 Alice 86";
        int x=78;
        ArrayList<String> arr=split(s);
        ArrayList<String> names=new ArrayList<>();
        ArrayList<Integer> nums=new ArrayList<>();
        for (int i=0;i<arr.size();i++) {
            if (i%2!=0) {
                if (Integer.parseInt(arr.get(i))>x) {
                    nums.add(Integer.parseInt(arr.get(i)));
                }
            } else {
                if (Integer.parseInt(arr.get(i+1))>x) {
                    names.add(arr.get(i));
                }
            }
        }
        int n=nums.size();
        for (int i=0;i<n-1;i++) {
            boolean check=true;
            for (int j=0;j<n-i-1;j++) {
                if (nums.get(j)<nums.get(j+1)) {
                    int temp=nums.get(j);
                    nums.set(j,nums.get(j+1));
                    nums.set(j+1,temp);
                    String stemp=names.get(j);
                    names.set(j,names.get(j+1));
                    names.set(j+1,stemp);
                    check=false;
                }
            }
            if (check) break;
        }
        s="";
        for (int i=0;i<names.size();i++) {
            if (i!=names.size()-1) s+=(names.get(i)+" "+nums.get(i)+" ");
            else s+=(names.get(i)+" "+nums.get(i));
        }
        System.out.println(s);
    }
}
