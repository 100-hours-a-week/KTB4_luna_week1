package Model.Entity;

public class Drama extends Video{
    private final int episodes;
    private final int episodeMinutes;
    public Drama(String title, String creator, int releaseYear, String resolution, String[] platforms, String[] subtitles, double rating, int episodes, int episodeMinutes) {
        super(title, creator, releaseYear, resolution, platforms, subtitles, rating);
        this.episodes = episodes;
        this.episodeMinutes = episodeMinutes;
    }
    public int getEpisodes() {
        return episodes;
    }
    public int getEpisodeMinutes() {
        return episodeMinutes;
    }
    @Override
    public void play(){
        super.play();
        System.out.printf("총 %d편 | 편당 %d분\n", getEpisodes(), getEpisodeMinutes());
    }
}
