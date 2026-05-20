package Model.Entity;

public abstract class Video extends Media{
    // 해상도
    private final String resolution;
    // 제공 플랫폼
    private String[] platforms;
    // 제공되는 자막
    private String[] subtitles;
    // 나중에 평점 추가 하면서 rating을 다시 계산하는 과정 추가?
    private double rating;

    public Video(String title, String creator, int releaseYear, String resolution, String[] platforms, String[] subtitles, double rating) {
        super(title, creator, releaseYear);
        this.platforms = platforms;
        this.resolution = resolution;
        this.subtitles = subtitles;
        this.rating = rating;
    }
    // getter
    public String getSubtitles() {
        return subtitles.length == 0 ? "없음" : String.join(", ", subtitles);
    }
    public double getRating() {
        return rating;
    }
    public String getResolution() {
        return resolution;
    }
    public String getPlatforms() {
        return platforms.length == 0 ? "없음" : String.join(", ", platforms);
    }
    @Override
    public void play(){
        System.out.printf("[Video] %s - %s\n", getTitle(), getCreator());
        System.out.printf("%s에서 시청 가능\n", getPlatforms());
        System.out.printf("해상도: %s | 평점: %.1f | 지원 자막: %s\n", getResolution(), getRating(), getSubtitles());
    }
}
