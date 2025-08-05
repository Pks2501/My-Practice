package LeetPractice05062025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductReviewAggregator {
	public static void main(String[] args) {
		List<Review> reviews = List.of(new Review(101, 5, "Excellent product!"), new Review(102, 4, "Works well"),
				new Review(101, 3, "Okay, but could be better"), new Review(103, 5, "Absolutely love it"),
				new Review(102, 2, "Not what I expected"), new Review(101, 4, "Pretty good overall"),
				new Review(103, 4, "Solid and reliable"));

		Map<Integer, Double> ratings = getProductReviewAggregator(reviews);
		System.out.println(ratings);

	}

	private static Map<Integer, Double> getProductReviewAggregator(List<Review> reviews) {
		return reviews.stream()
				.collect(Collectors.groupingBy(Review::getProductId, Collectors.averagingDouble(Review::getRating)))
				.entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey, entry -> Math.round(entry.getValue() * 100.0) / 100.0));
	}

}
