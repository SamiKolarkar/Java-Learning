package Assignments.Strings;

public class Q_7 {
    public static void main(String[] args) {
        String s = "064515";
        char mx = '0', smx = '0';
        for (int i = 0; i < s.length(); i++) {
            if (mx < s.charAt(i)) mx = s.charAt(i);
            if (smx<s.charAt(i) && s.charAt(i)!=mx) smx=s.charAt(i);
            System.out.println(mx+" "+smx);
        }
        System.out.println(smx);
    }
}