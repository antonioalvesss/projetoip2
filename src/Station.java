public class Station {

    private final String name;
    private final int numberPosts;
    private Bike[] bikes;
    private int bikeCount;


    public Station(String name,int numberPosts) {
        this.name = name;
        this.numberPosts = numberPosts;
        bikes = new Bike[numberPosts];
        bikeCount = 0;
    }


}