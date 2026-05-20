package Model.Entity;

public class Movie extends Video{
    private final int runtimeMinutes;
    private String contentRating;
    public Movie(String title, String director, int releaseYear,
                 int runtimeMinutes, String resolution, String[] platforms,
                  String[] subtitles, String contentRating, double rating) {
        super(title, director, releaseYear, resolution, platforms, subtitles, rating);
        this.runtimeMinutes = runtimeMinutes;
        this.contentRating = contentRating;
    }
    public String getContentRating() {
        return contentRating;
    }
    public String formattedRuntime() {
        return String.format("%d시간 %02d분", runtimeMinutes / 60, runtimeMinutes % 60);
    }
    @Override
    public void play() {
        super.play();
        System.out.printf("상영 시간: %s | 상영 등급: %s\n", formattedRuntime(), getContentRating());
    }
}
