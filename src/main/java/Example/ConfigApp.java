package Example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("Example")
public class ConfigApp {

    @Bean("b1")
    public Student getStudent1() {

        Student s1 = new Student();
        s1.setName("rahul");
        s1.setMarks(81.9);
        s1.setGender('M');

        return s1;
    }

    @Bean("b2")
    public Student getStudent2() {

        Student s1 = new Student();
        s1.setName("shweta");
        s1.setMarks(67.5);
        s1.setGender('F');

        return s1;
    }


    @Bean("b1")
    public Student getStudent3() {

        Student s1 = new Student();
        s1.setName("virat");
        s1.setMarks(98.4);
        s1.setGender('M');

        return s1;
    }

}
