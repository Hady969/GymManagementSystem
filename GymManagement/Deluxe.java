package project;

public class Deluxe extends Offers{
	public Deluxe() {
		super(100,"Deluxe");
		this.addActivity(new Activities("Gym","Gym equipement. Cardio, free weights, machines, calisthenics."));
		this.addActivity(new Activities("Pool","50m Indoors pool."));
		this.addActivity(new Activities("Spa","Everything you need in one spa. Hot tubs, massages, saunas..."));
		this.addActivity(new Activities("Fighting classes","Access to fighting classes: martial arts, boxing, MMA."));
		this.addActivity(new Activities("Courts","Basketball, Football, Tennis and Golf Courts."));
	}
}
