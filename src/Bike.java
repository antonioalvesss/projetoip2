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

    public int batteryAt(int minute) {
        return battery + Math.min(MAX_BATTERY - battery, minute - minutesStart);
    }


    public boolean isAvailable(int minute) {
        return batteryAt(minute) >= MIN_BATTERY;
    }


    public void startRide(int minute) {
        battery = batteryAt(minute);
        minutesStart = minute;
    }


    public void endRide(int minute) {
        int duration = minute - minutesStart;
        battery = Math.max(0, battery - duration / MINUTES_PER_PERCENT);
        minutesStart = minute;
    }


    public boolean comesBefore(Bike other, int minute) {
        int current = batteryAt(minute);
        int otherBattery = other.batteryAt(minute);
        return current > otherBattery ||
                (current == otherBattery && id.compareTo(other.id) < 0);

    }
}