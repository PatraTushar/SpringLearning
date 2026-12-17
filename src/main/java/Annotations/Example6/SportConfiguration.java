package Annotations.Example6;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("Annotations.Example6")
public class SportConfiguration {

    @Bean
    public Sport cricket() {

        Sport s = new Sport();
        s.setSportName("cricket");
        s.setNumberOfPlayers(11);
        s.setGameType("outdoor");
        return s;

    }

    @Bean
    public Sport football() {

        Sport s = new Sport();
        s.setSportName("football");
        s.setNumberOfPlayers(11);
        s.setGameType("outdoor");
        return s;

    }


    @Bean
    public Sport badminton() {

        Sport s = new Sport();
        s.setSportName("badminton");
        s.setNumberOfPlayers(2);
        s.setGameType("indoor");
        return s;

    }

}
