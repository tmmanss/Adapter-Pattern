public class VideoPlayerAdapter implements MediaPlayer {
    private final OldVideoPlayer oldPlayer;

    public VideoPlayerAdapter(OldVideoPlayer oldPlayer) {
        this.oldPlayer = oldPlayer;
    }

    @Override
    public void play(String fileName) {
        if (fileName.endsWith(".mp4")) {
            oldPlayer.playMp4(fileName);
        } else if (fileName.endsWith(".avi")) {
            oldPlayer.playAvi(fileName);
        } else {
            System.out.println("Unsupported format: " + fileName);
        }
    }
}
