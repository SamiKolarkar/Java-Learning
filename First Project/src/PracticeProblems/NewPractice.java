package PracticeProblems;

import java.util.*;

//class InvalidVoterIDException extends Exception {
//    public InvalidVoterIDException(String msg) {
//        super(msg);
//    }
//}

class Student implements Comparable<Student> { // Serializable {
    String name;
    public Student (String name) {
        this.name=name;
    }

    @Override
    public String toString() {
        return "PracticeProblems.Student{" +
                "name='" + name + '\'' +
                '}';
    }

    public int compareTo(Student o) {
        int compare=this.name.compareTo(o.name);
        if(compare>0) return 1;
        else if (compare<0) return -1;
        else return 0;
    }
}

class Compare implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        int compare=o1.name.compareTo(o2.name);
        if (compare>0) return 1;
        else if (compare<0) return -1;
        else return 0;
    }
}

public class NewPractice {
    public static void main(String[] args) {
//        try {
//            String temp=null;
//            System.out.println(temp.length());
//        } catch (NullPointerException e) {
//            System.out.println(">NullPointerException");
//        }
//
//        try {
//            int[] a=new int[0];
//        } catch(ArrayIndexOutOfBoundsException e) {
//            System.out.println(">Array index out of bounds of exception.");
//        }
//
//        try {
//            String s="124 ";
//            int num;
//            num=Integer.parseInt(s);
//        } catch (NumberFormatException e) {
//            System.out.println(">NumberFormatException.");
//        }
//
//        try {
//            String s="abcd";
//            System.out.println(s.charAt(10));
//        } catch (StringIndexOutOfBoundsException e) {
//            System.out.println(">String index out of bounds exception.");
//        }

//        try (Scanner sc=new Scanner(System.in)) {
//            System.out.print(">Enter the voter ID : ");
//            String id=sc.nextLine();
//            if (id.length()<7 || id.length()>7) throw new InvalidVoterIDException(">Invalid Voter ID.");
//            for (int i=0;i<id.length();i++) {
//                if ((i<3 && !(id.charAt(i)>=65 && id.charAt(i)<=90)) || (i>=3 && !(id.charAt(i)>=97 || id.charAt(i)<=122)))
//                    throw new InvalidVoterIDException(">Invalid Voter ID");
//            }
//            System.out.println(">Your voter is valid...");
//        } catch (Exception e) {
//            System.out.println(e);
//        } finally {
//            System.out.println(">Vote for India.");
//        }

//        try {
//            BufferedReader br=new BufferedReader(new FileReader("D:\\First Project\\src\\SampleFile"));
//            BufferedWriter bw=new BufferedWriter(new FileWriter("D:\\First Project\\src\\NewSampleFile.txt"));
//            String line=br.readLine();
//            while (line!=null) {
//                bw.write(line+"\n");
//                line=br.readLine();
//            }
//            bw.close();
//        } catch (Exception e) {
//            System.out.println(">Invalid Operation : "+e);
//        }

//        try {
//            BufferedReader br=new BufferedReader(new FileReader("D:\\First Project\\src\\NewSampleFile.txt"));
//            ArrayList<String> arr=new ArrayList<>();
//            String line=br.readLine();
//            while (line!=null) {
//                arr.add(line);
//                line=br.readLine();
//            }
//            for (int i=0;i<arr.size();i++) {
//                arr.set(i,arr.get(i).replace("language","programming language"));
//            }
//            BufferedWriter bw=new BufferedWriter(new FileWriter("D:\\First Project\\src\\SampleFile"));
//            for (String ele:arr) {
//                bw.write(ele+"\n");
//            }
//            bw.close();
//            br.close();
//        } catch (Exception e) {
//            System.out.println(">Invalid operation : "+e);
//        }

//        try {
//            BufferedReader br=new BufferedReader(new FileReader("D:\\First Project\\src\\SampleFile"));
//            String line=br.readLine();
//            String word="";
//            while (line!=null) {
//                String[] temp=line.split("\\s+");
//                for (int i=0;i<temp.length;i++) {
//                    if (temp[i].length()>word.length()) {
//                        word=temp[i];
//                    }
//                }
//                line=br.readLine();
//            }
//            br.close();
//            System.out.println(">The largest word is : "+word);
//        } catch (Exception e) {
//            System.out.println(">Invalid operation : "+e);
//        }

//        ArrayList<String> arr=new ArrayList<>();
//        Scanner sc=new Scanner(System.in);
//        for (int i=0;i<10;i++) {
//            arr.add(sc.next());
//        }
//        Iterator it= arr.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }

//        try {
//            PracticeProblems.Student s1=new PracticeProblems.Student("a");
//            PracticeProblems.Student s2=new PracticeProblems.Student("b");
//            PracticeProblems.Student s3=new PracticeProblems.Student("c");
//            ObjectOutputStream bw=new ObjectOutputStream(new FileOutputStream("D:\\First Project\\src\\NewSample.txt"));
//            bw.writeObject(s1);
//            bw.writeObject(s2);
//            bw.writeObject(s3);
//        } catch (Exception e) {
//            System.out.println(">Invalid operation : "+e);
//        }

        try {
            Student s1=new Student("a");
            Student s2=new Student("d");
            Student s3=new Student("c");
            ArrayList<Student> arr=new ArrayList<>();
            arr.add(s1);arr.add(s2);arr.add(s3);
            System.out.println(arr);
//            Collections.sort(arr);
//            System.out.println(arr);
            Compare c=new Compare();
            Collections.sort(arr,c);
            System.out.println(arr);
        } catch (Exception e) {
            System.out.println(">Invalid operation : "+e);
        }
    }
}
