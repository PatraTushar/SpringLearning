package Annotations.Example6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Player {

    @Autowired()
    @Qualifier("cricket")
    private Sport sport;

    public Sport getSport() {
        return sport;
    }
}
