package Model.Entity;

public abstract class Audio extends Media{
    private final int durationSeconds;
    private final int bitrates;
    private final String audioCodec;
    public Audio(String title, String creator, int releaseYear, int durationSeconds, int bitrates, String audioCodec) {
        super(title, creator, releaseYear);
        this.durationSeconds = durationSeconds;
        this.bitrates = bitrates;
        this.audioCodec = audioCodec;
    }
    public String getFormattedDuration(){
        return String.format("%d:%02d", durationSeconds / 60, durationSeconds % 60);
    }
    public String getBitrates(){
        return String.format("%dkbps", bitrates);
    }
    public String getAudioCodec(){
        return audioCodec;
    }
    @Override
    public void play() {
        System.out.printf("[Audio] %s - %s\n", getTitle(), getCreator());
        System.out.printf("길이: %s | 음질: %s | 코덱: %s\n", getFormattedDuration(), getBitrates(),  getAudioCodec());
    }
}