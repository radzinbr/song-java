import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;


public class Main 
{

     public static void limpar() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";
    public static final String YELLOW = "\u001B[33m";

    public static void digitar(String texto, String cor, int velocidade) throws InterruptedException {
        System.out.print(cor);
        for (int i = 0; i < texto.length(); i++) {
            System.out.print(texto.charAt(i));
            Thread.sleep(velocidade);
        }
        System.out.print(RESET + "\n");
    }

    public static void tocarMusica(String caminho) {
        try {
            File musica = new File("musica.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(musica);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);

                FloatControl volume = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
                volume.setValue(-20.0f);





            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        limpar();
        Thread.sleep(1500);
        
        tocarMusica("musica.wav"); // 🎵 começa a música

        digitar("And I can't move on, babydoll",CYAN, 80);
        Thread.sleep(500);

        digitar("Waitin' on calls, flippin' through stations", PURPLE,85);
        Thread.sleep(500);

        digitar("I'm outclassed and it's outrageous (ooh)",YELLOW, 93);

        digitar("And I'll take it all, babydoll",CYAN, 110);

        digitar("Whatever's been weighin' you down",PURPLE, 80);
        digitar("....",YELLOW, 80);
       
       
            Thread.sleep(5000);


    }

    
}
