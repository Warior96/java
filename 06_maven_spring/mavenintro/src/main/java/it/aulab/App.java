package it.aulab;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import it.aulab.models.Arm;
import it.aulab.models.Jeeg;
import it.aulab.services.JeegServiceImpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Jeeg jeeg = context.getBean("jeeg", Jeeg.class);
        System.out.println(jeeg);

        Arm armLeft = context.getBean("armLeft", Arm.class);
        System.out.println(jeeg.getArmLeft());
        System.out.println(armLeft);

        JeegServiceImpl jeegService = context.getBean("jeegService", JeegServiceImpl.class);
        jeegService.attack();
        jeegService.move();

    }
}
