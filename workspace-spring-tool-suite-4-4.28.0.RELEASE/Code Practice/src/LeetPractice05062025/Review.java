package LeetPractice05062025;

public class Review {
	private int productId;
	private int rating; // Between 1 and 5
	private String comment;

	public Review(int productId, int rating, String comment) {
		this.productId = productId;
		this.rating = rating;
		this.comment = comment;
	}

	public int getProductId() {
		return productId;
	}

	public int getRating() {
		return rating;
	}

	public String getComment() {
		return comment;
	}

}
