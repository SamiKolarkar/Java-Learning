package JavaConceptualProject;

import java.lang.reflect.Field;
import java.util.Collection;

public class Hashing {
    public static int hashCode(Object o) throws Exception {
        String simpleClassName=o.getClass().getSimpleName();
        int code=0;
        switch (simpleClassName) {
            case "Integer":
                Integer temp1=(Integer)o;
                code=temp1.intValue();
                break;
            case "String":
                String temp2=""+o;
                int sum1=0;
                for (char ch:temp2.toCharArray()) sum1+=(31*sum1+(int)ch);
                code=sum1;
                break;
            case "Boolean":
                Boolean temp3=(Boolean)o;
                if (temp3.booleanValue()) code=1031;
                else code=1037;
                break;
            case "Double":
                Double temp4=(Double)o;
                long hashCode1=Double.doubleToLongBits(temp4.doubleValue());
                code=(int)((hashCode1)^(hashCode1>>>32));
                break;
            case "Float":
                Float temp5=(Float)o;
                int hashCode2=Float.floatToIntBits(temp5.floatValue());
                code=(hashCode2)^(hashCode2>>>32);
                break;
            default:
                code=secondaryDatatypes(o);
        }
        return code;
    }

    private static int secondaryDatatypes(Object o) throws Exception {
        int sum=0;
        Boolean check=o.getClass().isArray();
        if (check) {
            Object[] arr=(Object[])o;
            System.out.println(o);
            for (Object ob:arr) {
                if (ob!=null) {
                    System.out.println(ob);
                    sum=(31*sum+Hashing.hashCode(ob));
                }
            }
            return sum;
        } else if (o instanceof Collection) {
            Collection<Object> c=(Collection<Object>)o;
            for (Object ob:c) {
                if (ob!=null) sum=(31*sum+Hashing.hashCode(ob));
            }
        } else {
            Field[] fields=o.getClass().getDeclaredFields();
            for (Field field:fields) {
                if (field!=null) sum=(31*sum+Hashing.hashCode(field.get(o)));
            }
        }
        return sum;
    }
}
