public class User {

    private static final int MIN_BALANCE = 100;
    private static final int BLOCK_MINUTES = 45;
    private static final int BLOCK_COST = 100;

    private final String name;
    private int balance;
    private Bike bike;
    private boolean riding;
    private int tripCount;
    private int totalMinutes;

    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
        riding = false;
        tripCount = 0;
        totalMinutes = 0;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int getTrips() {
        return tripCount;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public boolean isRiding() {
        return riding;
    }

    public boolean hasEnoughBalance() {
        return balance >= MIN_BALANCE;
    }

    public Bike getBike() {
        return bike;
    }

    public void pay(int amount) {
        balance += amount;
    }

    public void startRide(Bike bike, int minute) {
        this.bike = bike;
        bike.startRide(minute);
        riding = true;
    }


    public int endRide(int minute) {
        int duration = minute - bike.getMinutesStart();
        int cost = ((duration - 1) / BLOCK_MINUTES + 1) * BLOCK_COST;
        bike.endRide(minute);
        balance -= cost;
        tripCount++;
        totalMinutes += duration;
        riding = false;
        return cost;
    }

    public boolean comesBefore(User other) {
        return totalMinutes > other.totalMinutes
                || (totalMinutes == other.totalMinutes && name.compareTo(other.name) < 0);
    }
}