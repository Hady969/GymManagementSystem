package project;

public class Premium extends Offers{
	public Premium() {
		super(50,"Premium");
		this.addActivity(new Activities("Gym","Gym equipement. Cardio, free weights, machines, calisthenics."));
		this.addActivity(new Activities("Spa","Everything you need in one spa. Hot tubs, massages, saunas..."));
		this.addActivity(new Activities("Courts","Basketball, Football, Tennis and Golf Courts."));
	}
}
