package JavaPOE;

import java.util.HashSet;

class Employee {
    String EmployeeID,EmployeeName,DateOfJoining;

    public Employee(String employeeID, String employeeName, String dateOfJoining) {
        EmployeeID = employeeID;
        EmployeeName = employeeName;
        DateOfJoining = dateOfJoining;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "EmployeeID='" + EmployeeID + '\'' +
                ", EmployeeName='" + EmployeeName + '\'' +
                ", DateOfJoining='" + DateOfJoining + '\'' +
                '}';
    }
}

public class SortingEmployeeObjectsUsingHashSet {
    public static void main(String[] args) {
        HashSet<Employee> hs=new HashSet<>();
        Employee e1,e2,e3,e4,e5,e6,e7,e8,e9,e10;
        for (int i=0;i<10;i++) {
        }
    }
}
