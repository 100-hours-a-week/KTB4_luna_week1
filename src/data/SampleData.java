package data;

import Model.Entity.Drama;
import Model.Entity.Media;
import Model.Entity.Movie;
import Model.Entity.Music;

import java.util.ArrayList;
import java.util.List;

public class SampleData {

    // ── Music ──────────────────────────────────────────────────────────────
    // new Music(title, creator, releaseYear, durationSeconds, bitrates, audioCodec, genre)
    public static final List<Music> MUSIC_LIST = List.of(
            new Music("Dynamite",          "BTS",           2020, 199, 320, "AAC",  "K-Pop"),
            new Music("Shake It Off",      "테일러 스위프트",  2014, 219, 256, "MP3",  "Pop")
    );

    // ── Movie ──────────────────────────────────────────────────────────────
    // new Movie(title, director, releaseYear, runtimeMinutes, resolution,
    //           platforms[], subtitles[], contentRating, rating)
    public static final List<Movie> MOVIE_LIST = List.of(
            new Movie(
                    "인터스텔라", "크리스토퍼 놀란", 2014,
                    169, "4K",
                    new String[]{"Wavve", "쿠팡 플레이", "Apple TV"},
                    new String[]{"한국어", "영어"},
                    "12세 이상", 8.7
            ),
            new Movie(
                    "라라랜드", "데이미언 셔젤", 2016,
                    128, "1080p",
                    new String[]{"WATCHA", "Wavve", "쿠팡 플레이"},
                    new String[]{"한국어", "영어"},
                    "12세 이상", 8.0
            ),
            new Movie(
                    "F1 더 무비", "조셉 코신스키", 2025,
                    155, "4K",
                    new String[]{"Apple TV+", "쿠팡 플레이", "TVING", "Wavve"},
                    new String[]{"한국어", "영어", "프랑스어"},
                    "12세 이상", 7.9
            )
    );

    // ── Drama ──────────────────────────────────────────────────────────────
    // new Drama(title, creator, releaseYear, resolution,
    //           platforms[], subtitles[], rating, episodes, episodeMinutes)
    public static final List<Drama> DRAMA_LIST = List.of(
            new Drama(
                    "오징어 게임", "싸이런픽쳐스", 2021,
                    "4K",
                    new String[]{"Netflix"},
                    new String[]{"한국어", "영어", "일본어", "스페인어"},
                    8.0, 9, 60
            ),
            new Drama(
                    "체르노빌", "HBO", 2019,
                    "720P",
                    new String[]{"쿠팡 플레이"},
                    new String[]{"한국어", "영어"},
                    9.3, 5, 70
            )
    );
    public List<Music> getMusicList() {
        return MUSIC_LIST;
    }

    public List<Movie> getMovieList() {
        return MOVIE_LIST;
    }

    public List<Drama> getDramaList() {
        return DRAMA_LIST;
    }

    public List<Media> getAllList() {
        List<Media> all = new ArrayList<>();
        all.addAll(MUSIC_LIST);
        all.addAll(MOVIE_LIST);
        all.addAll(DRAMA_LIST);
        return all;
    }
}