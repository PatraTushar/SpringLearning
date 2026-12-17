package springUsingXML.Practice;

public class Student {

    private String name;

    private double marks;

    private Employee employee;

    public Student() {

        System.out.println(" student object is created ");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {

        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {

        return marks;
    }


    public void setEmployee(Employee employee) {

        this.employee = employee;
    }

    public Employee getEmployee() {

        return employee;
    }


    public void details() {

        System.out.println(" student name ->" + name);
        System.out.println(" student marks ->" + marks);
        System.out.println(" employee name ->" + employee.getName());
        System.out.println(" student company ->" + employee.getCompany());
    }


}
