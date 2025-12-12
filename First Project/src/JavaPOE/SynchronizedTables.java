package JavaPOE;

class Table extends Thread {
    int num;
    public Table(int num) {
        this.num=num;
        System.out.println(">The "+num+"'s table is : ");
    }
    synchronized public void run() {
        try {
            for (int i=1;i<=10;i++) {
                System.out.println(num+" X "+i+" = "+num*i);
            }
        } catch (Exception e) {
            System.out.println(">Invalid Operation.");
        }
    }
}

public class SynchronizedTables {
    public static void main(String[] args) throws Exception{
        Table t1=new Table(2);
//        t1.start();
        //t1.join();
        Table t2=new Table(5);
        t1.start();
        t2.start();
    }
}
