package Model;

import Model.Entity.Media;
import Model.Entity.Music;
import Model.Entity.Movie;
import Model.Entity.Drama;
import data.SampleData;

import java.util.*;
import java.util.Scanner;

public class MediaModel {
    private static final SampleData sampleData = new SampleData();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean flag = true;
        while(flag){
            printMainMenu();
            switch(sc.nextLine().trim()){
                case "1":
                    printAudioMenu();
                    break;
                case "2":
                    printVideoMenu();
                    break;
                case "3":
                    showTotal();
                    break;
                case "0":
                    flag = false;
                    break;
            }
        }
    }
    private static void printMainMenu() {
        System.out.println("*************************************");
        System.out.println("*             메인 메뉴              *");
        System.out.println("*     1. 음성 찾기   2. 영상 찾기      *");
        System.out.println("*     3. 전체 목록   0. 종료          *");
        System.out.println("*************************************");
        System.out.println("원하시는 메뉴를 입력해주세요 >> ");
    }
    private static void printAudioMenu() {
        System.out.println("*************************************");
        System.out.println("*             음성 찾기               *");
        System.out.println("*     1. 음원 찾기                    *");
        System.out.println("*     0. 메인메뉴로 돌아가기            *");
        System.out.println("*************************************");
        System.out.println("원하시는 메뉴를 입력해주세요 >> ");
        switch (sc.nextLine().trim()) {
            case "1":
                showMusicList();
                break;
            case "0":
                System.out.println();
                break;
            default:
                System.out.println("잘못된 입력입니다.\n");
        }
    }
    private static void printVideoMenu() {
        System.out.println("*************************************");
        System.out.println("*             영상 찾기               *");
        System.out.println("*     1. 영화       2. 드라마         *");
        System.out.println("*     0. 메인메뉴로 돌아가기            *");
        System.out.println("*************************************");
        System.out.println("원하시는 메뉴를 입력해주세요 >> ");
        switch (sc.nextLine().trim()) {
            case "1":
                showMovieList();
                break;
            case "2":
                showDramaList();
                break;
            case "0":
                System.out.println();
                break;
            default:
                System.out.println("잘못된 입력입니다.\n");
        }
    }
    private static void showTotal() {
        List<Media> mediaList = sampleData.getAllList();
        System.out.println("\n----- 전체 목록 -----");
        printNumberedList(mediaList);
    }

    private static void showMusicList() {
        List<Music> musicList = sampleData.getMusicList();

        System.out.println("\n----- 음악 목록 -----");
        printNumberedList(musicList);
        System.out.println("0. 메인 메뉴로 돌아가기");
        System.out.print("재생할 번호 선택 >> ");

        String input = sc.nextLine().trim();
        if (input.equals("0")) {
            System.out.println();
            return;
        }

        playByIndex(musicList, input);
    }

    private static void showMovieList() {
        List<Movie> movieList = sampleData.getMovieList();

        System.out.println("\n----- 영화 목록 -----");
        printNumberedList(movieList);
        System.out.println("0. 메인 메뉴로 돌아가기");
        System.out.print("재생할 번호 선택 >> ");

        String input = sc.nextLine().trim();
        if (input.equals("0")) {
            System.out.println();
            return;
        }

        playByIndex(movieList, input);
    }

    private static void showDramaList() {
        List<Drama> dramaList = sampleData.getDramaList();

        System.out.println("\n----- 드라마 목록 -----");
        printNumberedList(dramaList);
        System.out.println("0. 메인 메뉴로 돌아가기");
        System.out.print("재생할 번호 선택 >> ");

        String input = sc.nextLine().trim();
        if (input.equals("0")) {
            System.out.println();
            return;
        }

        playByIndex(dramaList, input);
    }
    private static void printNumberedList(List<? extends Media> list) {
        for (int i = 0; i < list.size(); i++) {
            Media m = list.get(i);
            System.out.printf("%d. %s\n", i + 1, m.getTitle());
        }
    }
    private static void playByIndex(List<? extends Media> list, String input) {
        try {
            int idx = Integer.parseInt(input) - 1;
            if (idx < 0 || idx >= list.size()) {
                System.out.println("범위를 벗어난 번호입니다.\n");
                return;
            }
            System.out.println("\n▶ ──────────────────────────────────");
            list.get(idx).play();
            System.out.println("▶ ──────────────────────────────────\n");
        } catch (NumberFormatException e) {
            System.out.println("숫자를 입력해 주세요.\n");
        }
    }
}
