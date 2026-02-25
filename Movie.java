class Movie {
    static String title;
    static String director;
    static String producer;
    static String language;
    static double budget;
    static double rating;
    static int duration; 
    public static boolean createMovie(String t, String d, String p,String lang, double b,double r, int dur) {
        boolean isMovieCreated = false;
        boolean isTitleValid = false;
        boolean isDirectorValid = false;
        boolean isProducerValid = false;
        boolean isLanguageValid = false;
        boolean isBudgetValid = false;
        boolean isRatingValid = false;
        boolean isDurationValid = false;
        if (t != null && !t.isEmpty()) {
            title = t;
            isTitleValid = true;
        } else {
            System.out.println("Title not valid");
        }

        if (d != null && !d.isEmpty()) {
            director = d;
            isDirectorValid = true;
        } else {
            System.out.println("Director not valid");
        }

        if (p != null && !p.isEmpty()) {
            producer = p;
            isProducerValid = true;
        } else {
            System.out.println("Producer not valid");
        }

        if (lang != null && !lang.isEmpty()) {
            language = lang;
            isLanguageValid = true;
        } else {
            System.out.println("Language not valid");
        }

        if (b > 0) {
            budget = b;
            isBudgetValid = true;
        } else {
            System.out.println("Budget not valid");
        }

        if (r >= 0 && r <= 10) {
            rating = r;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (dur > 0) {
            duration = dur;
            isDurationValid = true;
        } else {
            System.out.println("Duration not valid");
        }

        if (isTitleValid && isDirectorValid && isProducerValid &&
            isLanguageValid && isBudgetValid &&
            isRatingValid && isDurationValid) {

            isMovieCreated = true;
        }

        return isMovieCreated;
    }

    public static void getMovieDetails() {
        System.out.println("Fetching Movie Details...........");
        System.out.println("Title : " + title);
        System.out.println("Director : " + director);
        System.out.println("Producer : " + producer);
        System.out.println("Language : " + language);
        System.out.println("Budget : " + budget);
        System.out.println("Rating : " + rating);
        System.out.println("Duration : " + duration + " minutes");
    }
}