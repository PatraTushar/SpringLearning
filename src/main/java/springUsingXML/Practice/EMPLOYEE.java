package springUsingXML.Practice;

public class EMPLOYEE {

    private int empId;
    private String empName;

    private double salary;


    public EMPLOYEE() {

        System.out.println(" This is a default constructor  ");
    }

    public EMPLOYEE(int empId, String empName, double salary) {

        System.out.println(" This is a 3 args constructor ");
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }


    public EMPLOYEE(String empName, double salary) {

        System.out.println(" This is a 2 args constructor ");

        this.empName = empName;
        this.salary = salary;
    }

    public String toString() {

        return "{" + empId + "," + empName + "," + salary + "}";
    }



}
