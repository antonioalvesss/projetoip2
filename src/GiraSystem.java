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

    public boolean hasStation(String name) {
        return searchStation(name) != NOT_FOUND;
    }

    public boolean hasUser(String name) {
        return searchUser(name) != NOT_FOUND;
    }

    public boolean hasBike(String id) {
        return searchBike(id) != NOT_FOUND;
    }

    public boolean hasFullStation(String name) {
        return stations[searchStation(name)].isFull();
    }

    public boolean hasUserHaveBike(String name) {
        return users[searchUser(name)].isRiding();
    }

    public boolean hasMinimumMoney(String name) {
        return users[searchUser(name)].hasEnoughBalance();
    }

    public boolean hasBikeBattery(String stationName, int minute){
        return stations[searchStation(stationName)].hasAvailableBike(minute);
    }

    public boolean hasBikeInStation(String stationName) {
        return !stations[searchStation(stationName)].isEmpty();
    }

    public boolean hasTrips(){
       boolean found = false;
       for( int i = 0; i < userCount && !found; i++){
           found = users[i].getTrips() > 0;
       }
       return found;
    }

    public void addStation(String stationName, int numberPosts) {
        if( stationCount == stations.length){
            growStation();
        }
        stations[stationCount++] = new Station(stationName,numberPosts);
    }

    public void addBike(String id, String stationName) {
        if( bikeCount == bikes.length){
            growBikes();
        }
        Bike bike = new Bike(id);
        bikes[bikeCount++] = bike;
        stations[searchStation(stationName)].addBike(bike);
    }

    public void addUser(String name,int money) {
        if( userCount == users.length){
            growUsers();
        }
        users[userCount++] = new User(name,money);
    }

    public void changeBalance(String name, int money){
        users[searchUser(name)].pay(money);
    }

    public int getBalance(String name){
        return users[searchUser(name)].getBalance();
    }

    public String pickupBike(String userName, String stationName, int minute) {

    }

    public void updateBattery(String name, int minutes) {

    }

    public int returnBike(String userName, String stationName, int  minutes){

    }

   public iterator topUsers(){

   }

    private int  searchStation(String name) {
        for( int i = 0; i < stationCount; i++){
            if( stations[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    private int  searchUser(String name) {
        for( int i = 0; i < userCount; i++){
            if( users[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    private int  searchBike(String id) {
        for( int i = 0; i < bikeCount; i++){
            if( bikes[i].getId().equals(id))
                return i;
        }
        return NOT_FOUND;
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