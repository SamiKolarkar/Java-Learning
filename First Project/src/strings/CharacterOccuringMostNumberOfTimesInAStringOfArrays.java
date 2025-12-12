package strings;

public class CharacterOccuringMostNumberOfTimesInAStringOfArrays {
    public static void main(String[] args) {
        String[] strings = {"apple", "banana", "cherry", "apple"};
        int[] arr=new int[26];
        for (int i=0;i<strings.length;i++) {
            for (int j=0;j<strings[i].length();j++) {
                arr[strings[i].charAt(j)-97]+=1;
            }
        }
        int mx=Integer.MIN_VALUE,idx=0;
        for (int i=0;i<arr.length;i++) {
            if (mx>arr[i]) {
                mx=arr[i];
                idx=i;
            }
        }
        System.out.println((char)(97+idx));
    }
}
