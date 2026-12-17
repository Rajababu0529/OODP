package Workshop;

public class RajaCompetitor {
	private final int competitorID;
	private Name name;
	private String  level;
	private String country;
	
	public  RajaCompetitor(int competitorID, Name name, String level, String country) {
		 if (competitorID >= 0) {
		        this.competitorID = competitorID;
		 }else {
			 throw new IllegalArgumentException("Competitor ID cannot be negative");
		 }

		this.name = name;
		setLevel(level);
		this.country = country;
	}

	public int getcompetitorID() {
		return competitorID;
	}
//	public void setcompetitorID(int id) {
//		if(id >= 0) {
//			this.competitorID = id;
//		}else {
//			System.out.println("Competitor id can't be negative.");
//		}
//	}
	
	public Name getName() {
		return name;
	}
	public void setName(Name name) {
		this.name = name;
	}
	
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		if(level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
			this.level = level;
		}else {
			System.out.println("Invalid level !");
		}
	}
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	public double getOverallScore(double p, double c, double b) {
	    return (p + c + b) / 3;
	}

	public double getOverallScore(double p, double c, double b, boolean weighted) {

	    if (level.equals("Beginner")) {
	        return (p + c + b) / 3;
	    }
	    else if (level.equals("Intermediate")) {
	        return (p * 0.5) + (c * 0.3) + (b * 0.2);
	    }
	    else if (level.equals("Advanced")) {
	        return (p * 0.7) + (c * 0.2) + (b * 0.1);
	    }

	    return 0;
	
	}
}
