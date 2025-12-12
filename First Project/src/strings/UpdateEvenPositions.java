package strings;

public class UpdateEvenPositions {
    public static void main(String[] args) {
        String s="Hello Programmer!,this is a Java Program";
        String newString="";
        for (int i=0;i<=s.length()-1;i++) {
            if (i%2==0) newString+='a';
            else newString+=s.charAt(i);
        } System.out.println(newString);
    }
}
