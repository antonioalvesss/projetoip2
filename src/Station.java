// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * Um posto de bicicletas com um número fixo de docas, onde as bicicletas ficam arrumadas.
 */
public class Station {

    private final String name;
    private final int numberPosts;
    private final Bike[] bikes;
    private int bikeCount;


    /**
     * Construtor: cria um posto com todas as docas livres.
     * @param name: o nome único do posto.
     * @param numberPosts: o número de docas do posto.
     * @pre: name != null && numberPosts >= 1
     */
    public Station(String name, int numberPosts) {
        this.name = name;
        this.numberPosts = numberPosts;
        bikes = new Bike[numberPosts];
        bikeCount = 0;
    }


    /**
     * Devolve o nome do posto.
     * @return o nome do posto.
     */
    public String getName() {
        return name;
    }


    /**
     * Devolve o número de docas do posto.
     * @return a capacidade do posto.
     */
    public int getNumberPosts() {
        return numberPosts;
    }


    /**
     * Devolve o número de bicicletas arrumadas no posto.
     * @return o número de docas ocupadas.
     */
    public int getBikeCount() {
        return bikeCount;
    }

    /**
     * Devolve a bicicleta na posição dada.
     * @param index: a posição da bicicleta.
     * @return a bicicleta nessa posição.
     * @pre: 0 <= index < getBikeCount()
     */
    public Bike getBike(int index) {
        return bikes[index];
    }


    /**
     * Indica se todas as docas estão ocupadas.
     * @return true se o posto não tiver docas livres; false no caso contrário.
     */
    public boolean isFull() {
        return bikeCount == numberPosts;
    }


    /**
     * Indica se não há bicicletas no posto.
     * @return true se todas as docas estiverem livres; false no caso contrário.
     */
    public boolean isEmpty() {
        return bikeCount == 0;
    }


    /**
     * Arruma uma bicicleta numa doca livre.
     * @param bike: a bicicleta a arrumar.
     * @pre: bike != null && !isFull()
     */
    public void addBike(Bike bike) {
        bikes[bikeCount] = bike;
        bikeCount++;
    }


    /**
     * Retira a bicicleta da posição dada, mantendo a ordem das restantes.
     * @param index: a posição da bicicleta a retirar.
     * @return a bicicleta retirada.
     * @pre: 0 <= index < getBikeCount()
     */
    public Bike removeBike(int index) {
        Bike bike = bikes[index];
        for (int i = index; i < bikeCount - 1; i++) {
            bikes[i] = bikes[i + 1];
        }
        bikeCount--;
        bikes[bikeCount] = null;
        return bike;
    }


    /**
     * Devolve a posição da bicicleta a levantar: a bicicleta disponível com mais
     * bateria nesse minuto, com empates desfeitos pelo identificador.
     * @param minute: o minuto em que uma bicicleta é levantada.
     * @return a posição dessa bicicleta, ou -1 se nenhuma tiver bateria suficiente.
     */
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


    /**
     * Indica se alguma bicicleta pode ser levantada no minuto dado.
     * @param minute: o minuto em que uma bicicleta seria levantada.
     * @return true se alguma bicicleta tiver bateria suficiente nesse minuto.
     */
    public boolean hasAvailableBike(int minute) {
        return bestBikeIndex(minute) != -1;
    }


    /**
     * Ordena as bicicletas e devolve um iterador sobre elas, da maior para a menor bateria.
     * @param minute: o minuto em que as baterias são comparadas.
     * @return um iterador sobre as bicicletas do posto.
     */
    public BikeIterator bikeIterator(int minute) {
        sortBikes(minute);
        return new BikeIterator(bikes, bikeCount);
    }

    /**
     * Ordena as bicicletas arrumadas por seleção, usando Bike.comesBefore.
     * @param minute: o minuto em que as baterias são comparadas.
     */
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