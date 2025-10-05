public class Amplifier {
    Tuner tuner;
    Player player;

    public Amplifier(Tuner tuner, Player player) {
        this.tuner = tuner;
        this.Player = player;
    }

    public void on(){System.out.println("Amplifier On");}
    public void off(){System.out.println("Amplifier Off");}
    public void setStreamingPlayer(){System.out.println("Amplifier Set Streaming Player");}
    public void setStereoSound(){System.out.println("Amplifier Set Stereo Sound");}
    public void setSurroundSound(){System.out.println("Amplifier Set Stereo Surround Sound");}
    public void setTuner(){System.out.println("Amplifier Set Tuner");}
    public void setVolume(){System.out.println("Amplifier Set Volume");}
    public String toString(){return "";}

}
