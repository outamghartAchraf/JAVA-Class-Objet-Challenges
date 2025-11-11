public class Movie {
    String title;
    float rating;

    public  Movie(String title, float rating) {
        this.title = title;
        this.rating = rating;
    }

    public void displayRating() {
        System.out.println("Movie: " + title);
        if (rating > 8) {
            System.out.println("Rating: Excellent");
        } else if (rating >= 5) {
            System.out.println("Rating: Good");
        } else {
            System.out.println("Rating: Poor");
        }
    }


}
