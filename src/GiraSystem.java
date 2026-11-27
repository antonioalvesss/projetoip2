public class GiraSystem {

    private static final int INITIAL_SIZE = 10;
    private static final int NOT_FOUND = -1;
    private Station[] stations;
    private Bike[] bikes;
    private User[] users;
    private int bikeCount;
    private int userCount;
    private int postCount;

    public GiraSystem() {
        stations = new Station[INITIAL_SIZE ];
        bikes = new Bike[INITIAL_SIZE ];
        users = new User[INITIAL_SIZE ];
        bikeCount =0;
        userCount =0;
        postCount =0;
    }

    public boolean hasStation(String name){

    }


    public void addStation(String name,int numberPosts){


    }

    public boolean hasBike(String id){
        return false; // TODO
    }

    public boolean  hasFullStation(String name){
        return false; // TODO
    }


    public void  addBikeStation(String id, String name){

    }


    public boolean  hasUser(String name){
        return false; // TODO
    }

    public void  addUser(String name){

    }

    public boolean hasUserHaveBike(String name){
        return false; // TODO
    }


    public boolean  hasMinumeMoney(String name,int minute){
        return false; // TODO
    }


    public boolean hasBikeBattery(String name){
        return false; // TODO
    }


    public void   pickupBike(String id, String name){

    }

    public boolean hasStationFull(String name){
        return false; // TODO
    }


    public boolean hasBikeInStation(String name){
        return false; // TODO
    }

    public void updateBattery(String name, int minutes){

    }

    private boolean isStationsFull(){
        return postCount== stations.length;
    }

    private void growStation(){
        Station[] tmp = new Station[stations.length * 2 ];
        for( int i = 0 ; i < postCount ; i++){
            tmp[i] = stations[i];
            stations = tmp;
        }
    }

    private void growBike(){
        Station[] tmp = new Station[bikes.length * 2 ];
        for( int i = 0 ; i < bikeCount ; i++){
            tmp[i] = bikes[i];
            bikes = tmp;
        }
    }

    private void growUsers(){
        Station[] tmp = new Station[users.length * 2 ];
        for( int i = 0 ; i < userCount ; i++){
            tmp[i] = users[i];
            users = tmp;
        }
    }

}