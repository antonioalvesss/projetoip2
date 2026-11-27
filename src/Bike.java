public class Bike {


    private static final int MAX_BATTERY = 100;
    private final String id;
    private  int battery;
    private int minutesStart;

    public Bike(String id) {
        this.id = id;
        this.battery = MAX_BATTERY;
        this.minutesStart =  0;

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