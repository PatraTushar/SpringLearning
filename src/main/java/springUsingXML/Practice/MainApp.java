package springUsingXML.Practice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext container = new ClassPathXmlApplicationContext("practice.xml");
       EMPLOYEE e1=(EMPLOYEE) container.getBean("c3");
        System.out.println(e1);



    }
}
