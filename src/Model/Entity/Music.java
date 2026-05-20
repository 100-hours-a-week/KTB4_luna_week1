package Model.Entity;

public class Music extends Audio {
    private final String genre;
    public Music(String title, String creator, int releaseYear, int durationSeconds, int bitrates, String audioCodec, String genre) {
        super(title, creator, releaseYear, durationSeconds, bitrates, audioCodec);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }
    @Override
    public void play() {
        super.play();
        System.out.printf("장르: %s | 발매: %d\n", getGenre(), getReleaseYear());
    }
}
