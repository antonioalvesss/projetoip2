// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * O sistema de bicicletas partilhadas: gere os postos, as bicicletas e os utilizadores.
 */
public class GiraSystem {

    private static final int INITIAL_SIZE = 10;
    private static final int NOT_FOUND = -1;
    private static final int BLOCK_MINUTES = 45;
    private static final int BLOCK_COST = 100;
    private Station[] stations;
    private Bike[] bikes;
    private User[] users;
    private int bikeCount;
    private int userCount;
    private int stationCount;

    /**
     * Construtor: cria um sistema sem postos, bicicletas nem utilizadores.
     */
    public GiraSystem() {
        stations = new Station[INITIAL_SIZE];
        bikes = new Bike[INITIAL_SIZE];
        users = new User[INITIAL_SIZE];
        bikeCount = 0;
        userCount = 0;
        stationCount = 0;
    }

    /**
     * Indica se existe um posto com o nome dado.
     * @param name: o nome de um posto.
     * @return true se o posto existir; false no caso contrário.
     */
    public boolean hasStation(String name) {
        return searchStation(name) != NOT_FOUND;
    }

    /**
     * Indica se existe um utilizador com o nome dado.
     * @param name: o nome de um utilizador.
     * @return true se o utilizador estiver registado; false no caso contrário.
     */
    public boolean hasUser(String name) {
        return searchUser(name) != NOT_FOUND;
    }

    /**
     * Indica se existe uma bicicleta com o identificador dado.
     * @param id: o identificador de uma bicicleta.
     * @return true se a bicicleta existir; false no caso contrário.
     */
    public boolean hasBike(String id) {
        return searchBike(id) != NOT_FOUND;
    }

    /**
     * Indica se o posto não tem docas livres.
     * @param name: o nome de um posto.
     * @return true se o posto estiver cheio; false no caso contrário.
     * @pre: hasStation(name)
     */
    public boolean hasFullStation(String name) {
        return stations[searchStation(name)].isFull();
    }

    /**
     * Indica se o utilizador tem uma bicicleta em uso.
     * @param name: o nome de um utilizador.
     * @return true se o utilizador estiver em viagem; false no caso contrário.
     * @pre: hasUser(name)
     */
    public boolean hasUserHaveBike(String name) {
        return users[searchUser(name)].isRiding();
    }

    /**
     * Indica se o saldo do utilizador chega para iniciar uma viagem.
     * @param name: o nome de um utilizador.
     * @return true se o utilizador tiver o saldo mínimo; false no caso contrário.
     * @pre: hasUser(name)
     */
    public boolean hasMinimumMoney(String name) {
        return users[searchUser(name)].hasEnoughBalance();
    }

    /**
     * Indica se o posto tem uma bicicleta com bateria suficiente no minuto dado.
     * @param stationName: o nome de um posto.
     * @param minute: o minuto em que uma bicicleta seria levantada.
     * @return true se for possível levantar uma bicicleta; false no caso contrário.
     * @pre: hasStation(stationName)
     */
    public boolean hasBikeBattery(String stationName, int minute){
        return stations[searchStation(stationName)].hasAvailableBike(minute);
    }

    /**
     * Indica se o posto tem pelo menos uma bicicleta.
     * @param stationName: o nome de um posto.
     * @return true se o posto tiver bicicletas; false no caso contrário.
     * @pre: hasStation(stationName)
     */
    public boolean hasBikeInStation(String stationName) {
        return !stations[searchStation(stationName)].isEmpty();
    }

    /**
     * Indica se já foi concluída pelo menos uma viagem.
     * @return true se algum utilizador tiver concluído uma viagem; false no caso contrário.
     */
    public boolean hasTrips(){
        boolean found = false;
        for( int i = 0; i < userCount && !found; i++){
            found = users[i].getTrips() > 0;
        }
        return found;
    }

    /**
     * Cria um posto e guarda-o.
     * @param stationName: o nome do novo posto.
     * @param numberPosts: o número de docas do novo posto.
     * @pre: !hasStation(stationName) && numberPosts >= 1
     */
    public void addStation(String stationName, int numberPosts) {
        if( stationCount == stations.length){
            growStation();
        }
        stations[stationCount++] = new Station(stationName,numberPosts);
    }

    /**
     * Cria uma bicicleta e arruma-a no posto.
     * @param id: o identificador da nova bicicleta.
     * @param stationName: o nome do posto onde a bicicleta fica arrumada.
     * @pre: !hasBike(id) && hasStation(stationName) && !hasFullStation(stationName)
     */
    public void addBike(String id, String stationName) {
        if( bikeCount == bikes.length){
            growBikes();
        }
        Bike bike = new Bike(id);
        bikes[bikeCount++] = bike;
        stations[searchStation(stationName)].addBike(bike);
    }

    /**
     * Regista um utilizador.
     * @param name: o nome do novo utilizador.
     * @param money: o saldo inicial, em cêntimos.
     * @pre: !hasUser(name) && money >= 0
     */
    public void addUser(String name,int money) {
        if( userCount == users.length){
            growUsers();
        }
        users[userCount++] = new User(name,money);
    }

    /**
     * Adiciona dinheiro ao saldo de um utilizador.
     * @param name: o nome do utilizador.
     * @param money: o valor a adicionar, em cêntimos.
     * @pre: hasUser(name) && money > 0
     */
    public void changeBalance(String name, int money){
        users[searchUser(name)].pay(money);
    }

    /**
     * Devolve o saldo de um utilizador.
     * @param name: o nome do utilizador.
     * @return o saldo, em cêntimos.
     * @pre: hasUser(name)
     */
    public int getBalance(String name){
        return users[searchUser(name)].getBalance();
    }

    /**
     * Devolve o número de docas de um posto.
     * @param name: o nome do posto.
     * @return a capacidade do posto.
     * @pre: hasStation(name)
     */
    public int capacity(String name){
        return stations[searchStation(name)].getNumberPosts();
    }

    /**
     * Devolve o número de bicicletas arrumadas num posto.
     * @param name: o nome do posto.
     * @return o número de docas ocupadas.
     * @pre: hasStation(name)
     */
    public int occupiedDocks(String name){
        return stations[searchStation(name)].getBikeCount();
    }

    /**
     * Entrega ao utilizador a melhor bicicleta do posto e inicia a viagem.
     * @param userName: o nome do utilizador.
     * @param stationName: o nome do posto onde a bicicleta é levantada.
     * @param minute: o minuto do levantamento.
     * @return o identificador da bicicleta levantada.
     * @pre: hasUser(userName) && !hasUserHaveBike(userName) && hasMinimumMoney(userName)
     *       && hasStation(stationName) && hasBikeBattery(stationName, minute)
     */
    public String pickupBike(String userName, String stationName, int minute) {
        Station station = stations[searchStation(stationName)];
        Bike bike = station.removeBike(station.bestBikeIndex(minute));
        users[searchUser(userName)].startRide(bike, minute);
        return bike.getId();
    }

    /**
     * Termina a viagem do utilizador, arrumando a bicicleta no posto.
     * @param userName: o nome do utilizador.
     * @param stationName: o nome do posto onde a bicicleta é devolvida.
     * @param minute: o minuto da devolução.
     * @return o custo da viagem, em cêntimos.
     * @pre: hasUser(userName) && hasUserHaveBike(userName)
     *       && hasStation(stationName) && !hasFullStation(stationName)
     */
    public int returnBike(String userName, String stationName, int minute){
        User user = users[searchUser(userName)];
        int cost = user.endRide(minute);
        stations[searchStation(stationName)].addBike(user.getBike());
        return cost;
    }

    /**
     * Devolve um iterador sobre os utilizadores com mais viagens, ordenados por total
     * de minutos (do maior para o menor) e depois por nome.
     * @return um iterador sobre esses utilizadores.
     * @pre: hasTrips()
     */
    public UserIterator topUsers(){
        int max = maxTrips();
        User[] top = new User[countUsersWithTrips(max)];
        int n = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i].getTrips() == max) {
                top[n++] = users[i];
            }
        }
        sortUsers(top);
        return new UserIterator(top, top.length);
    }

    /**
     * Devolve um iterador sobre as bicicletas de um posto, da maior para a menor bateria.
     * @param name: o nome do posto.
     * @param minute: o minuto em que as baterias são observadas.
     * @return um iterador sobre as bicicletas do posto.
     * @pre: hasStation(name)
     */
    public BikeIterator stationBikes(String name, int minute){
        return stations[searchStation(name)].bikeIterator(minute);
    }

    /**
     * Devolve o maior número de viagens concluídas por um utilizador.
     * @return o número máximo de viagens entre todos os utilizadores.
     */
    private int maxTrips() {
        int max = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i].getTrips() > max) {
                max = users[i].getTrips();
            }
        }
        return max;
    }

    /**
     * Devolve quantos utilizadores têm exatamente o número de viagens dado.
     * @param trips: um número de viagens.
     * @return o número de utilizadores com esse número de viagens.
     */
    private int countUsersWithTrips(int trips) {
        int count = 0;
        for (int i = 0; i < userCount; i++) {
            if (users[i].getTrips() == trips) {
                count++;
            }
        }
        return count;
    }

    /**
     * Ordena os utilizadores por seleção, usando User.comesBefore.
     * @param list: o vetor de utilizadores a ordenar.
     * @pre: list != null
     */
    private void sortUsers(User[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < list.length; j++) {
                if (list[j].comesBefore(list[best])) {
                    best = j;
                }
            }
            User tmp = list[i];
            list[i] = list[best];
            list[best] = tmp;
        }
    }

    /**
     * Devolve a posição de um posto no vetor de postos.
     * @param name: o nome do posto.
     * @return a posição do posto, ou NOT_FOUND se não existir.
     */
    private int  searchStation(String name) {
        for( int i = 0; i < stationCount; i++){
            if( stations[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    /**
     * Devolve a posição de um utilizador no vetor de utilizadores.
     * @param name: o nome do utilizador.
     * @return a posição do utilizador, ou NOT_FOUND se não existir.
     */
    private int  searchUser(String name) {
        for( int i = 0; i < userCount; i++){
            if( users[i].getName().equals(name))
                return i;
        }
        return NOT_FOUND;
    }

    /**
     * Devolve a posição de uma bicicleta no vetor de bicicletas.
     * @param id: o identificador da bicicleta.
     * @return a posição da bicicleta, ou NOT_FOUND se não existir.
     */
    private int  searchBike(String id) {
        for( int i = 0; i < bikeCount; i++){
            if( bikes[i].getId().equals(id))
                return i;
        }
        return NOT_FOUND;
    }

    /**
     * Duplica a capacidade do vetor de postos.
     */
    private void growStation() {
        Station[] tmp = new Station[stations.length * 2];
        for (int i = 0; i < stationCount; i++) {
            tmp[i] = stations[i];
        }
        stations = tmp;
    }

    /**
     * Duplica a capacidade do vetor de bicicletas.
     */
    private void growBikes() {
        Bike[] tmp = new Bike[bikes.length * 2];
        for (int i = 0; i < bikeCount; i++) {
            tmp[i] = bikes[i];
        }
        bikes = tmp;
    }

    /**
     * Duplica a capacidade do vetor de utilizadores.
     */
    private void growUsers() {
        User[] tmp = new User[users.length * 2];
        for (int i = 0; i < userCount; i++) {
            tmp[i] = users[i];
        }
        users = tmp;
    }
}