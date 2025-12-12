package JavaPOE;

import java.util.LinkedList;
import java.util.Stack;

abstract class College {
    static String collegeName="WIT,Solapur";
    public abstract String moodleIPAddr();
}

class CSE extends College {
    @Override
    public String moodleIPAddr() {
        return "192.168.1.78/moodle";
    }
}

class Entc extends College {
    @Override
    public String moodleIPAddr() {
        return "192.168.1.78/moodle";
    }
}

class Mech extends College {
    @Override
    public String moodleIPAddr() {
        return "192.168.1.77/moodle";
    }
}

public class AbstractClassExample {
    public static void main(String[] args) {
        CSE c1=new CSE();
        System.out.println(c1.moodleIPAddr());
        Entc e1=new Entc();
        System.out.println(e1.moodleIPAddr());
        Mech m1=new Mech();
        System.out.println(m1.moodleIPAddr());
    }
}
