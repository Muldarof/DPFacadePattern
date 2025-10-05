//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Tuner tuner = new Tuner(new Amplifier());
        StreamingPlayer player = new StreamingPlayer(new Amplifier());
        Amplifier amp = new Amplifier(tuner)



    }
}