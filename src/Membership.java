/**
 * Membership class - represents a membership plan
 */
public class Membership {
    private String planName;
    private int duration; // in months
    private double fee;

    public Membership(String planName, int duration, double fee) {
        this.planName = planName;
        this.duration = duration;
        this.fee = fee;
    }

    // Getters and Setters
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    // Show plan details
    public String showPlan() {
        return "Plan: " + planName + " | Duration: " + duration + " months | Fee: $" + fee;
    }
}
