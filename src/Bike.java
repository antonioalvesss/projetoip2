public class Bike {
    private static final int MAX_BATTERY = 100;
    private static final int MIN_BATTERY = 20;
    private static final int MINUTES_PER_PERCENT = 5;
    private final String id;
    private int battery;
    private int minutesStart;


    public Bike(String id) {
        this.id = id;
        battery = MAX_BATTERY;
        minutesStart = 0;
    }


    public int getMinutesStart() {
        return minutesStart;
    }


    public int getBattery() {
        return battery;
    }


    public String getId() {
        return id;
    }
}