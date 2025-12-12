package PracticeProblems;

class ParentClass {
    String name;
    int property;
    String surname;
    public ParentClass(String name,int property,String surname) {
        this.name=name;
        this.property=property;
        this.surname=surname;
    }

    @Override
    public String toString() {
        return "ParentClass{" +
                "name='" + name + '\'' +
                ", property=" + property +
                ", surname='" + surname + '\'' +
                '}';
    }

    public String getName() {
        return this.name;
    }
}

interface ParentInterface {
    int getProperty();
    void printSurname();
}

class ChildClass extends ParentClass implements ParentInterface{
    String childName;
    public ChildClass(String name,int property,String surname) {
        super(name,property,surname);
    }

    @Override
    public String toString() {
        return "ChildClass{" +
                "name='" + this.name + '\'' +
                ", property=" + property +
                ", surname='" + surname + '\'' +
                '}';
    }
    public int getProperty() {
        return this.property;
    }
    public void printSurname() {
        System.out.println(this.surname);
    }
    public boolean noProperty() {
        return this.property==0;
    }
}

public class InheritanceUpcasting {
    public static void main(String[] args) {
        ParentClass p1=new ParentClass("abc",1500000,"xyz");
        ChildClass  c1=new ChildClass("efg",0,"xyz");
        System.out.println(p1);
        System.out.println(c1);
        ParentClass c2=new ChildClass("def",0,"xyz");
        System.out.println(c2);
        System.out.println(c1.getProperty());
        System.out.println(c2.getName());
        //System.out.println(c2.getProperty());    --------> Gives error bcz ParentClass is the blueprint4
        //                                                    & it does not have this method
        ParentInterface c3=new ChildClass("inter",0,"xyz");
        //System.out.println(c3.noProperty());     --------> Same in cases of interfaces
        c3.printSurname();
    }
}
