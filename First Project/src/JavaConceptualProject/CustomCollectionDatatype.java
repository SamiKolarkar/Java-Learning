package JavaConceptualProject;

import java.util.*;

class MyCollection implements Collection {
    private Object[] itemList;
    private static int capacity=2;
    private float threshold=1.5f;
    private int currIndex=-1;
    public MyCollection() {
        this.itemList=new Object[capacity];
    }
    public MyCollection(int initial,int threshold) {
        this.itemList=new Object[initial];
        this.threshold=threshold;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public boolean contains(Object o) {
        return false;
    }

    @Override
    public Iterator iterator() {
        return null;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public Object[] toArray(Object[] objects) {
        return new Object[0];
    }

    @Override
    public boolean add(Object data) {
        try {
            if (itemList.length==capacity) {
                this.capacity=(int)(this.capacity*this.threshold);
                Object[] newList=new Object[this.capacity];
                for (int i=0;i<itemList.length;i++) newList[i]=itemList[i];
                itemList=newList;
            }
            this.itemList[++this.currIndex]=data;
        } catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }
        return true;
    }

    @Override
    public boolean remove(Object o) {
        return false;
    }

    @Override
    public boolean addAll(Collection collection) {
        return false;
    }

    @Override
    public void clear() {

    }

    @Override
    public boolean retainAll(Collection collection) {
        return false;
    }

    @Override
    public boolean removeAll(Collection collection) {
        return false;
    }

    @Override
    public boolean containsAll(Collection collection) {
        return false;
    }

    public Object[] getItemList() {
        return itemList;
    }

    public void setItemList(Object[] itemList) {
        this.itemList = itemList;
    }

    @Override
    public String toString() {
        return "MyCollection{" +
                "itemList=" + this.itemList +
                "hashcode=" + hashCode() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MyCollection that = (MyCollection) o;
        return Objects.deepEquals(itemList, that.itemList);
    }

    @Override
    public int hashCode() {
        try {
            return (Hashing.hashCode(this.itemList));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

public class CustomCollectionDatatype {
    public static void main(String[] args) {
        MyCollection m1=new MyCollection();
        m1.add(12);
        m1.add(32);
        System.out.println(m1);
        m1.add(13);
        m1.add(23);
        m1.add(132);
        System.out.println(m1);
        m1.add(2);
        m1.add(34);
        System.out.println(m1);
    }
}
