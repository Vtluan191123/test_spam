package vn.vtluan.test_spam_warehouse.design_pattern.structural.facade;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.Amplifier;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.DvdPlayer;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem.Projector;

// Facade: cung cap mot cong vao don gian, che di trinh tu goi nhieu subsystem phuc tap ben trong
public class HomeTheaterFacade {
    private final Amplifier amplifier;
    private final DvdPlayer dvdPlayer;
    private final Projector projector;

    public HomeTheaterFacade(Amplifier amplifier, DvdPlayer dvdPlayer, Projector projector) {
        this.amplifier = amplifier;
        this.dvdPlayer = dvdPlayer;
        this.projector = projector;
    }

    public void watchMovie(String movie) {
        projector.on();
        amplifier.on();
        dvdPlayer.play(movie);
    }

    public void endMovie() {
        dvdPlayer.stop();
        amplifier.off();
        projector.off();
    }
}
