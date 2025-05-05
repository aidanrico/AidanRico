package ap20212024;

import java.util.*;

public class ReviewAnalysis {
    private Review[] allReviews;

    public ReviewAnalysis(Review[] reviews) {
        allReviews = reviews;
    }

   
    public double getAverageRating() {
        int total = 0;
        for (Review r : allReviews) {
            total += r.getRating();
        }
        return (double) total / allReviews.length;
    }

   
    public ArrayList<String> collectComments() {
        ArrayList<String> result = new ArrayList<>();
        for (Review r : allReviews) {
            if (r.getRating() <= 2) {
                result.add(r.getComment() + " (rating: " + r.getRating() + ")");
            }
        }
        return result;
    }
}
