package JavaPOE;

import java.util.Scanner;

public class IPAddress {
    public static void main(String[] args) {
        System.out.print(">Enter the IP address : ");
        Scanner sc=new Scanner(System.in);
        String ipAddr=sc.nextLine();
        String[] addrresoln=ipAddr.split("\\.");
        if (Integer.parseInt(addrresoln[0])<0 || Integer.parseInt(addrresoln[0])>255) System.out.println(">Invalid IP address.");
        else if (Integer.parseInt(addrresoln[0])<=127) System.out.println(">The given IP address belongs to class A.");
        else if (Integer.parseInt(addrresoln[0])<=191) System.out.println(">The given IP address belongs to class B.");
        else if (Integer.parseInt(addrresoln[0])<=223) System.out.println(">The given IP address belongs to class C.");
        else if (Integer.parseInt(addrresoln[0])<=239) System.out.println(">The given IP address belongs to class D.");
        else System.out.println(">The given IP address belongs to class E.");
    }
}
