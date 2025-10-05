//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Amplifier amp = new Amplifier();
        Tuner tuner = new Tuner(amp);
        StreamingPlayer player = new StreamingPlayer(amp);

        amp.setTuner(tuner);
        amp.setStreamingPlayer(player);

        PopcornPopper popper = new PopcornPopper();
        Screen screen = new Screen();
        Projector projector = new Projector();
        TheaterLights lights = new TheaterLights();

        HomeTheaterFacade hometheater = new HomeTheaterFacade(amp, tuner, player, projector, lights, screen, popper);

        hometheater.WatchMovie("Raiders of the Lost Ark");
        hometheater.endMovie();




    }
}