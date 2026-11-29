// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * Iterador sobre as primeiras bikeCount bicicletas de um vetor de bicicletas.
 */
public class BikeIterator {

    private final Bike[] bikes;
    private final int bikeCount;
    private int current;

    /**
     * Construtor: cria um iterador posicionado antes da primeira bicicleta.
     * @param bikes: o vetor de bicicletas a percorrer.
     * @param bikeCount: o número de bicicletas no vetor.
     * @pre: bikes != null && 0 <= bikeCount <= bikes.length
     */
    public BikeIterator( Bike[] bikes, int bikeCount){
        this.bikes = bikes;
        this.bikeCount = bikeCount;
        current = 0;
    }

    /**
     * Indica se ainda há bicicletas por percorrer.
     * @return true se for possível chamar next(); false no caso contrário.
     */
    public boolean hasNext(){
        return current < bikeCount;
    }

    /**
     * Devolve a próxima bicicleta e avança.
     * @return a próxima bicicleta.
     * @pre: hasNext()
     */
    public Bike next(){
        return bikes[current++];
    }
}