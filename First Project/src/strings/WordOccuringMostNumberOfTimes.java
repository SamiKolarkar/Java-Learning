package strings;

public class WordOccuringMostNumberOfTimes {
    public static void main(String[] args) {
        String s="Hello World , I am learning Java . I like to play chess";
        int countSpaces=0;
        for (int i=0;i<s.length();i++) {
            if (s.charAt(i)==' ') countSpaces++;
        }
        String[] arr=new String[countSpaces+1];
        int i=0,j=0,k=0;
        while (j<s.length()) {
            if (s.charAt(j)!=' ') j++;
            else {
                arr[k]=s.substring(i,j);
                j++;i=j;k++;
            }
        }
        String word="";
        int count=0;
        for (int a=0;a<arr.length;a++) {
            String temp = arr[a];
            int curr=0;
            for (int b = a + 1; b < arr.length; b++) {
                if (temp.equals(arr[b])) curr++;
            }
            if (curr>count) {
                count=curr;word=temp;
            }
        }
        System.out.println(word);
    }
}
