public class Sample {
    public static void main(String[] args) {
        String statement="I am home today and I was at home yesterday as well as i will be home tomorrow";
        System.out.println(statement.length());
        System.out.println(statement.indexOf("home"));
        System.out.println(statement.lastIndexOf("home"));
        System.out.println(statement.isEmpty());
        System.out.println(statement.toLowerCase());
        System.out.println(statement.toUpperCase());
        System.out.println(statement.substring(12));
        System.out.println(statement.substring(8,34));
        System.out.println(String.valueOf(12).getClass());
        int[] temp={1,3,42,32};
        System.out.println(String.valueOf(temp));
    }
}
