public class Main {
    public static void main(String[] args) {
        MediaPlayer player = new VideoPlayerAdapter(new OldVideoPlayer());

        player.play("movie.mp4");
        player.play("clip.avi");
        player.play("song.mp3");
    }
}
