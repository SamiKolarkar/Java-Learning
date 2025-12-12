package Assignments.BasicSortingAlgorithms;

public class SortStringArrayUsingBubbleSortAlgorithm {
    public static Boolean compare(String a,String b) { //Compares if next element is predecessor lexicographically
        int i=0,j=0;
        while (i<a.length() && j<b.length()) {
            if (a.charAt(i)!=b.charAt(j)) {
                if (a.charAt(i)>b.charAt(j)) return true;
                if (a.charAt(i)<b.charAt(j)) return false;
            }
            i++;j++;
        }
        if (a.length()>b.length()) return true;
        else return false;
    }
    public static void main(String[] args) {
        String[] arr={"sami","sam","apple","app"};
        for (int i=0;i<arr.length-1;i++) {
            for (int j=0;j<arr.length-1-i;j++) {
                if (compare(arr[j],arr[j+1])) {
                    String temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for (String ele:arr) System.out.print(ele+" ");
    }
}
