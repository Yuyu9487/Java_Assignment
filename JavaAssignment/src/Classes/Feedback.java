package Classes;

public class Feedback {

	private int id;
	private String attitude;
	private int star_ratings;
	private int quality;
	private int timeliness;

	public Feedback(int id, String attitude, int star_ratings, int quality, int timeliness) {
		this.id = id;
		this.setAttitude(attitude);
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
		if(star_ratings < 1 || star_ratings > 5) {
			System.out.println("Can only put betweeen 1 - 5") ;
		}
		else {
			this.star_ratings = star_ratings;
		}
		
			
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAttitude() {
		return attitude;
	}

	public void setAttitude(String attitude) {
		attitude = attitude.trim();
		if ( attitude == null || attitude.isEmpty()) {
			System.out.println("Please insert a comment for your services!! Thank you");
		}
		else {
			this.attitude = attitude;
		}
		
	}
	
	public String ToString() {
		return "User" + ", id: " + id + "star_ratings" + star_ratings;
	}

}
