
public class Feedback {

	private int id;
	private String attitude;
	private int star_ratings;
	private int quality;
	private int timeliness;

	public Feedback(int id, String attitude, int star_ratings, int quality, int timeliness) {
		this.id = id;
		this.attitude = attitude;
		this.star_ratings = star_ratings;
		this.quality = quality;
		this.timeliness = timeliness;
	
	}

	public int getTimeliness() {
		return timeliness;
	}

	public void setTimeliness(int timeliness) {
		this.timeliness = timeliness;
	}

	public int getQuality() {
		return quality;
	}

	public void setQuality(int quality) {
		this.quality = quality;
	}

	public int getStar_ratings() {
		return star_ratings;
	}

	public void setStar_ratings(int star_ratings) {
		this.star_ratings = star_ratings;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	
	public String ToString() {
		return "User" + ", id: " + id + "star_ratings" + star_ratings ;
	}
}
