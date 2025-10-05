import java.util.stream.Stream;

public class Amplifier {
    Tuner tuner;
    StreamingPlayer player;

    public Amplifier(Tuner tuner, StreamingPlayer player) {
        this.tuner = tuner;
        this.player = player;
    }
    public Amplifier() {

    }


    public void on(){System.out.println("Amplifier On");}
    public void off(){System.out.println("Amplifier Off");}
    public void setStreamingPlayer(StreamingPlayer player){
        System.out.println("Amplifier Set Streaming Player");
        this.player = player;
    }
    public void setTuner(Tuner tuner){
        System.out.println("Amplifier Set Tuner");
        this.tuner = tuner;
    }
    public void setStereoSound(){System.out.println("Amplifier Set Stereo Sound");}
    public void setSurroundSound(){System.out.println("Amplifier Set Stereo Surround Sound");}
    public void setTuner(){System.out.println("Amplifier Set Tuner");}
    public void setVolume(int volume){System.out.println("Amplifier Set Volume to " + volume);}
    public String toString(){return "";}

}
