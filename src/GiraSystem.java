public class GiraSystem {

    private static final int INITIAL_SIZE = 10;
    private static final int NOT_FOUND = -1;
    private Station[] stations;
    private Bike[] bikes;
    private User[] users;
    private int bikeCount;
    private int userCount;
    private int stationCount;

    public GiraSystem() {
        stations = new Station[INITIAL_SIZE];
        bikes = new Bike[INITIAL_SIZE];
        users = new User[INITIAL_SIZE];
        bikeCount = 0;
        userCount = 0;
        stationCount = 0;
    }

    private int  hasStation(String name) {
        for( int i = 0; i < stationCount; i++){
            if( stations[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    private int  hasUser(String name) {
        for( int i = 0; i < userCount; i++){
            if( users[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    private int  hasBike(String id) {
        for( int i = 0; i < bikeCount; i++){
            if( bikes[i].getId().equals(id))
                return i;
        }
        return NOT_FOUND;
    }


    public boolean hasFullStation(String name) {
        return false; // TODO
    }

    public boolean hasUserHaveBike(String name) {
        return false; // TODO
    }

    public boolean hasMinumeMoney(String name, int minute) {
        return false; // TODO
    }


    public boolean hasBikeBattery(String name) {
        return false; // TODO
    }

    public boolean hasStationFull(String name) {
        return false; // TODO
    }

    public boolean hasBikeInStation(String name) {
        return false; // TODO
    }

    public void addStation(String name, int numberPosts) {


    }




    public void addBikeStation(String id, String name) {

    }


    public void addUser(String name) {

    }



    public void pickupBike(String id, String name) {

    }

    public void updateBattery(String name, int minutes) {

    }


    private boolean isStationsFull() {
        return stationCount == stations.length;
    }

    private void growStation() {
        Station[] tmp = new Station[stations.length * 2];
        for (int i = 0; i < stationCount; i++) {
            tmp[i] = stations[i];
        }
        stations = tmp;
    }

    private void growBikes() {
        Bike[] tmp = new Bike[bikes.length * 2];
        for (int i = 0; i < bikeCount; i++) {
            tmp[i] = bikes[i];
        }
        bikes = tmp;
    }

    private void growUsers() {
        User[] tmp = new User[users.length * 2];
        for (int i = 0; i < userCount; i++) {
            tmp[i] = users[i];
        }
        users = tmp;
    }

}