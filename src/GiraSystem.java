public class GiraSystem {

    private Station[] stations;
    private Bike[] bikes;
    private User[] users;



    public GiraSystem() {
        stations = new Station[numStations];
        bikes = new Bike[numBikes];
        users = new User[numUsers];
    }


    public boolean hasStation(String name){
        return false; // TODO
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
}