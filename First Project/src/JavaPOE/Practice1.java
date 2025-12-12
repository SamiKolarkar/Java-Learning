package JavaPOE;

class Parent {
    String name;
    int age;
    public Parent(String name,int age)  {
        System.out.println(">This is from Parent class.");
        this.name=name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return ">Name : "+this.name+", Age : "+this.age;
    }
}

class Child extends Parent {
    String property;
    public Child(String name,int age,String property) {
        super(name,age);
        System.out.println(">This is from Child class.");
        this.property=property;
    }
}
public class Practice1 {
    public static void main(String[] args) {
        Parent p=new Parent("sachin",56);
        System.out.println(p.getName());
        System.out.println(p.getAge());
        Child c=new Child("suyash",23,"Yes");
        System.out.println(c.getName());
        System.out.println(c.getAge());
    }
}
