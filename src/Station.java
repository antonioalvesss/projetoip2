public class Station {

    private final String name;
    private final int numberPosts;
    private final Bike[] bikes;
    private int bikeCount;


    public Station(String name, int numberPosts) {
        this.name = name;
        this.numberPosts = numberPosts;
        bikes = new Bike[numberPosts];
        bikeCount = 0;
    }


    public String getName() {
        return name;
    }


    public int getNumberPosts() {
        return numberPosts;
    }


    public int getBikeCount() {
        return bikeCount;
    }

    public Bike getBike(int index) {
        return bikes[index];
    }


    public boolean isFull() {
        return bikeCount == numberPosts;
    }


    public boolean isEmpty() {
        return bikeCount == 0;
    }


    public void addBike(Bike bike) {
        bikes[bikeCount] = bike;
        bikeCount++;
    }


    public Bike removeBike(int index) {
        Bike bike = bikes[index];
        bikeCount--;
        bikes[index] = bikes[bikeCount];
        return bike;
    }


    public int bestBikeIndex(int minute) {
        int best = -1;
        for (int i = 0; i < bikeCount; i++) {
            if (bikes[i].isAvailable(minute) && (best == -1 || bikes[i].comesBefore(bikes[best], minute))) {
                best = i;
            }
        }
        return best;
    }


    public boolean hasAvailableBike(int minute) {
        return bestBikeIndex(minute) != -1;
    }



    public void sortBikes(int minute) {
        private int  searchStation(String name) {
            for( int i = 0; i < stationCount; i++){
                if( stations[i].getName().equals(name))
                    return i;
            }
            return NOT_FOUND;
        }
    }
}