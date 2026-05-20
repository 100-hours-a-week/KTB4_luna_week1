package Model.Entity;

public abstract class Media {
    private final String title;
    private final String creator;
    private final int releaseYear;

    public Media(String title, String creator, int releaseYear) {
        this.title = title;
        this.creator = creator;
        this.releaseYear = releaseYear;
    }
    public String getTitle() {
        return title;
    }
    public String getCreator() {
        return creator;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public abstract void play();
}
