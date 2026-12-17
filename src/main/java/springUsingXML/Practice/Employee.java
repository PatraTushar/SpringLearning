package springUsingXML.Practice;

public class Employee {

    private String name;
    private String company;

    public Employee(){

        System.out.println(" employee object is created ");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }
}
