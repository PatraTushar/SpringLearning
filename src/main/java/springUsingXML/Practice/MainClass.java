package springUsingXML.Practice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {

    public static void main(String[] args) {

        ApplicationContext container = new ClassPathXmlApplicationContext("practice.xml");
        Student s = (Student) container.getBean("s1");
        s.details();
    }
}
