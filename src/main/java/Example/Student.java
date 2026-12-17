package Example;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private String name;
    private double marks;

    private char gender;


    public Student() {

        System.out.println(" student object is created ");
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public double getMarks() {
        return marks;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public char getGender() {
        return gender;
    }

    public void info() {

        System.out.println(name);
        System.out.println(marks);
        System.out.println(gender);
    }
}

