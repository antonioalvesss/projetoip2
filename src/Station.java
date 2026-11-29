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
            if (bikes[i].isAvailable(minute)
                    && (best == -1 || bikes[i].comesBefore(bikes[best], minute))) {
                best = i;
            }
        }
        return best;
    }


    public boolean hasAvailableBike(int minute) {
        return bestBikeIndex(minute) != -1;
    }

    
    public BikeIterator bikeIterator(int minute) {
        sortBikes(minute);
        return new BikeIterator(bikes, bikeCount);
    }

    // Sorts the docked bikes with selection sort, using Bike.comesBefore.
    public void sortBikes(int minute) {
        for (int i = 0; i < bikeCount - 1; i++) {
            int best = i;
            for (int j = i + 1; j < bikeCount; j++) {
                if (bikes[j].comesBefore(bikes[best], minute)) {
                    best = j;
                }
            }
            Bike tmp = bikes[i];
            bikes[i] = bikes[best];
            bikes[best] = tmp;
        }
    }
}