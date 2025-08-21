import javax.sound.sampled.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;

class SoundPlayer {

    //  audio data as a byte array
    private static final byte[] CROWD_CHEERING_AUDIO = {82, 73, 70, 70, 36, 16, 8, 0, 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, 1, 0, -128, 62, 0, 0, 0, -4, 0, 0, 2, 0, 16, 0,
            100, 97, 116, 97, 0, 16, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private static final byte[] COMMENTATOR_VOICE_AUDIO = {82, 73, 70, 70, 36, 16, 8, 0, 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, 1, 0, -128, 62, 0, 0, 0, -4, 0, 0, 2, 0, 16, 0,
            100, 97, 116, 97, 0, 16, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};



    public static void playPublicVoice() {
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new ByteArrayInputStream(CROWD_CHEERING_AUDIO))) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            System.out.println("Public voice playing (crowd sounds).");

            Thread.sleep(10000);
            clip.stop();
            clip.close();
            System.out.println("Public voice stopped.");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void playCommentatorVoice() {
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new ByteArrayInputStream(COMMENTATOR_VOICE_AUDIO))) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
            System.out.println("Commentator voice playing.");

            Thread.sleep(5000);
            clip.stop();
            clip.close();
            System.out.println("Commentator voice stopped.");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Thread publicThread = new Thread(SoundPlayer::playPublicVoice);
        publicThread.start();

        Thread commentatorThread = new Thread(SoundPlayer::playCommentatorVoice);
        commentatorThread.start();

        try {
            publicThread.join();
            commentatorThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both sounds have finished.");
    }
}