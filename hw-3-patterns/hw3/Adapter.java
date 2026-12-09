package hw3;

interface MediaPlayer {
    void play(String filename);
}

interface AdvancedMediaPlayer {
    void playMp4(String filename);
    void playVlc(String filename);
}

class Mp4Player implements AdvancedMediaPlayer {
    public void playMp4(String f) { System.out.println("Играет mp4: " + f); }
    public void playVlc(String f) { /* не умеет */ }
}

class VlcPlayer implements AdvancedMediaPlayer {
    public void playMp4(String f) { /* не умеет */ }
    public void playVlc(String f) { System.out.println("Играет vlc: " + f); }
}

class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer player;

    MediaAdapter(String filename) {
        if (filename.endsWith(".mp4")) player = new Mp4Player();
        else if (filename.endsWith(".vlc")) player = new VlcPlayer();
    }

    public void play(String filename) {
        if (filename.endsWith(".mp4")) player.playMp4(filename);
        else if (filename.endsWith(".vlc")) player.playVlc(filename);
    }
}

class AudioPlayer implements MediaPlayer {
    public void play(String filename) {
        if (filename.endsWith(".mp3")) {
            System.out.println("Играет mp3: " + filename);
        } else {
            new MediaAdapter(filename).play(filename);
        }
    }
}

public class Adapter {
    public static void main(String[] args) {
        MediaPlayer player = new AudioPlayer();
        player.play("song.mp3");
        player.play("movie.mp4");
        player.play("clip.vlc");
    }
}