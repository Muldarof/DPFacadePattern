public class Tuner {
    Amplifier amplifier;

    public Tuner(Amplifier amplifier) {
        this.amplifier = amplifier;
    }

    public void on(){System.out.println("Tuner On");}
    public void off(){System.out.println("Tuner Off");}
    public void setAm(){System.out.println("Tuner Set to AM");}
    public void setFm(){System.out.println("Tuner Set to FM");}
    public void setFrequency(float frequency){System.out.println("Tuner Frequency set to " + frequency);}
    public String toString(){return "";}


}
