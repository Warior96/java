package it.aulab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import it.aulab.models.Arm;
import it.aulab.models.Jeeg;
import it.aulab.models.Leg;
import it.aulab.repositories.JeegRepository;

@Component("jeegService")
public class JeegServiceImpl implements JeegService {

    @Autowired
    private JeegRepository jeegRepository;

    public JeegRepository getJeegRepository() {
        return jeegRepository;
    }

    public void setJeegRepository(JeegRepository jeegRepository) {
        this.jeegRepository = jeegRepository;
    }

    @Override
    public void attack() {
        // controllo se jeeg non è null
        if (this.jeegRepository.getJeeg() != null) {
            Jeeg jeeg = this.jeegRepository.getJeeg();
            Arm armLeft = jeeg.getArmLeft();
            Arm armRight = jeeg.getArmRight();
            armLeft.attack();
            armRight.attack();
        }
    }

    @Override
    public void move() {
        if (this.jeegRepository.getJeeg() != null) {
            Jeeg jeeg = this.jeegRepository.getJeeg();
            Leg legs = jeeg.getLegs();
            legs.walkForward();
            legs.walkBackward();
        }
    }

}
