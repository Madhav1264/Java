interface Camera {
    default void start() {
        System.out.println("Camera is starting");
    }
}

interface MusicPlayer {
    default void start() {
        System.out.println("Music Player is starting");
    }
}

// Resolving diamond problem using overriding
class Smartphone implements Camera, MusicPlayer {

    @Override
    public void start() {
        System.out.println("Smartphone is starting both Camera and Music Player");
    }
}

public class DiomandRealLife {
    public static void main(String[] args) {
        Smartphone s = new Smartphone();
        s.start();
    }
}