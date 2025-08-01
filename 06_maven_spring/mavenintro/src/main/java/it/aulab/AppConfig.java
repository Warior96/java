package it.aulab;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import it.aulab.models.Arm;
import it.aulab.models.Jeeg;
import it.aulab.models.Leg;

@Configuration
@ComponentScan("it.aulab")
public class AppConfig {

    // BEAN
    @Bean(name = "jeeg")
    public Jeeg getJeeg() {
        return new Jeeg(getArmLeft(), getArmRight(), getLegs());
    }

    @Bean(name = "armLeft")
    @Scope("prototype")
    public Arm getArmLeft() {
        return new Arm(Side.LEFT);
    }

    @Bean(name = "armRight")
    public Arm getArmRight() {
        return new Arm(Side.RIGHT);
    }

    @Bean(name = "legs")
    public Leg getLegs() {
        return new Leg();
    }

}
