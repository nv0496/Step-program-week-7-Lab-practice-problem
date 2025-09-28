class Content {
    String title;

    Content(String title) {
        this.title = title;
    }

    void play() {
        System.out.println("Now playing: " + title);
    }
}

class Movie extends Content {
    double rating;
    int duration;
    boolean subtitles;

    Movie(String title, double rating, int duration, boolean subtitles) {
        super(title);
        this.rating = rating;
        this.duration = duration;
        this.subtitles = subtitles;
    }

    void showDetails() {
        System.out.println("Movie: " + title + " | Rating: " + rating + " | Duration: " + duration + " mins");
        System.out.println("Subtitles available: " + subtitles);
    }
}

class TVSeries extends Content {
    int seasons;
    int episodes;

    TVSeries(String title, int seasons, int episodes) {
        super(title);
        this.seasons = seasons;
        this.episodes = episodes;
    }

    void suggestNextEpisode() {
        System.out.println("Next episode of " + title + " is ready to watch.");
    }
}

class Documentary extends Content {
    String[] tags;

    Documentary(String title, String[] tags) {
        super(title);
        this.tags = tags;
    }

    void showRelatedContent() {
        System.out.print("Documentary: " + title + " | Tags: ");
        for (String t : tags) {
            System.out.print(t + " ");
        }
        System.out.println();
    }
}

public class StreamingPlatform {
    public static void main(String[] args) {
        Content[] watchlist = {
            new Movie("Inception", 8.8, 148, true),
            new TVSeries("Stranger Things", 4, 34),
            new Documentary("Planet Earth", new String[]{"Nature", "Wildlife"})
        };

        for (Content c : watchlist) {
            c.play();

            if (c instanceof Movie) {
                Movie m = (Movie) c;
                m.showDetails();
            } else if (c instanceof TVSeries) {
                TVSeries s = (TVSeries) c;
                s.suggestNextEpisode();
            } else if (c instanceof Documentary) {
                Documentary d = (Documentary) c;
                d.showRelatedContent();
            }
            System.out.println();
        }
    }
}
