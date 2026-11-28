public class BikeIterator {

    private final Bike[] bikes;
    private final int bikeCount;
    private int current;

 public BikeIterator( Bike[] bikes, int bikeCount){
     this.bikes = bikes;
     this.bikeCount = bikeCount;
     current = 0;
 }

 public boolean hasNext(){
     return current < bikeCount;
 }

 public Bike next(){
     return bikes[current++];
 }
}
