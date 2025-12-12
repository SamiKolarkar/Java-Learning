package ExceptionHandling;

class Demo {
    public void a() throws Exception {
        b();
    }
    public void b() throws Exception {
        int num1=8;
        int num2=0;
        int result=num1/num2;
        System.out.println(result);
    }
}

public class ThrowsKeyword {
    public static void main(String[] args) {
        Demo d=new Demo();
        try {
            d.a();
        } catch (Exception e) {
            System.out.println(">Error "+e.getMessage());
        }
    }
}
