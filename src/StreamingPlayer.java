public class StreamingPlayer {
    Amplifier amplifier;

    public StreamingPlayer(Amplifier amplifier) {
        this.amplifier = amplifier;
    }

    public void on(){System.out.println("Streaming Player On");}
    public void off(){System.out.println("Streaming Player Off");}
    public void pause(){System.out.println("Streaming Player Pause");}
    public void play(String movie){System.out.println("Streaming Player Play " + movie);}
    public void setSurroundAudio(){System.out.println("Streaming Player Set Surround Audio");}
    public void setTwoChannelAudio(){System.out.println("Streaming Player Set Two Channel Audio");}
    public void stop(String movie){System.out.println("Streaming Player Stopped " + movie);}
    public String toString(){return "";}


}
