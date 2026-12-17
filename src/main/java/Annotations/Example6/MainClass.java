package Annotations.Example6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {

    public static void main(String[] args) {

        ApplicationContext container = new AnnotationConfigApplicationContext(SportConfiguration.class);

        Player p = (Player) container.getBean("player");
        System.out.println(p.getSport().getSportName());
        System.out.println(p.getSport().getNumberOfPlayers());
        System.out.println(p.getSport().getGameType());
    }
}
