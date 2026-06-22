package week_4;

interface Playable {
    void play();
    void pause();
}

class MusicPlayer implements Playable {
    public void play() {
        System.out.println("Playing music");
    }

    public void pause() {
        System.out.println("Music paused");
    }
}

class VideoPlayer implements Playable {
    public void play() {
        System.out.println("Playing video");
    }

    public void pause() {
        System.out.println("Video paused");
    }
}

public class Ex9 {
    public static void main(String[] args) {
        Playable p1 = new MusicPlayer();
        Playable p2 = new VideoPlayer();

        p1.play();
        p1.pause();
        p2.play();
        p2.pause();
    }
}