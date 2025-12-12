public class VarArgsExample {
    public static void add(int... args) {
        int sum=0;
        for (int i=0;i<args.length;i++) {
            sum+=args[i];
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        add(1,2,3);
    }
}
