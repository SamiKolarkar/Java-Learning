package JavaPOE;

class A1 {
    String demo;

    @Override
    public String toString() {
        return "A{" +
                "demo='" + demo + '\'' +
                '}';
    }
}
public class UseOfinstanceOfOperator {
    public static void main(String[] args) {
        A1 a=new A1();
        if (a instanceof A1) System.out.println(true);
        else System.out.println(false);
    }
}
