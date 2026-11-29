// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * Um utilizador registado, com saldo em cêntimos, que pode andar com uma bicicleta de cada vez.
 */
public class User {

    private static final int MIN_BALANCE = 100;
    private static final int BLOCK_MINUTES = 45;
    private static final int BLOCK_COST = 100;

    private final String name;
    private int balance;
    private Bike bike;
    private boolean riding;
    private int tripCount;
    private int totalMinutes;

    /**
     * Construtor: cria um utilizador que não está em viagem e não tem viagens.
     * @param name: o nome único do utilizador.
     * @param balance: o saldo inicial, em cêntimos.
     * @pre: name != null && balance >= 0
     */
    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
        riding = false;
        tripCount = 0;
        totalMinutes = 0;
    }

    /**
     * Devolve o nome do utilizador.
     * @return o nome do utilizador.
     */
    public String getName() {
        return name;
    }

    /**
     * Devolve o saldo do utilizador.
     * @return o saldo, em cêntimos (pode ser negativo depois de uma viagem).
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Devolve o número de viagens concluídas do utilizador.
     * @return o número de viagens concluídas.
     */
    public int getTrips() {
        return tripCount;
    }

    /**
     * Devolve o total de minutos de todas as viagens concluídas do utilizador.
     * @return a soma das durações das viagens concluídas, em minutos.
     */
    public int getTotalMinutes() {
        return totalMinutes;
    }

    /**
     * Indica se o utilizador está em viagem.
     * @return true se o utilizador tiver uma bicicleta em uso; false no caso contrário.
     */
    public boolean isRiding() {
        return riding;
    }

    /**
     * Indica se o saldo chega para iniciar uma viagem.
     * @return true se o saldo for pelo menos o saldo mínimo (100 cêntimos).
     */
    public boolean hasEnoughBalance() {
        return balance >= MIN_BALANCE;
    }

    /**
     * Devolve a bicicleta da última viagem do utilizador.
     * @return a bicicleta em uso, ou a da última viagem se o utilizador não estiver em viagem.
     */
    public Bike getBike() {
        return bike;
    }

    /**
     * Adiciona dinheiro ao saldo do utilizador.
     * @param amount: o valor a adicionar, em cêntimos.
     * @pre: amount > 0
     */
    public void pay(int amount) {
        balance += amount;
    }

    /**
     * Inicia uma viagem com a bicicleta dada.
     * @param bike: a bicicleta levantada pelo utilizador.
     * @param minute: o minuto em que a viagem começa.
     * @pre: !isRiding() && bike != null && a bicicleta está disponível nesse minuto
     */
    public void startRide(Bike bike, int minute) {
        this.bike = bike;
        bike.startRide(minute);
        riding = true;
    }


    /**
     * Termina a viagem: cobra blocos de 45 minutos (100 cêntimos cada) e conta a viagem.
     * @param minute: o minuto em que a bicicleta é devolvida.
     * @return o custo da viagem, em cêntimos.
     * @pre: isRiding() && minute > o minuto em que a viagem começou
     */
    public int endRide(int minute) {
        int duration = minute - bike.getMinutesStart();
        int cost = ((duration - 1) / BLOCK_MINUTES + 1) * BLOCK_COST;
        bike.endRide(minute);
        balance -= cost;
        tripCount++;
        totalMinutes += duration;
        riding = false;
        return cost;
    }

    /**
     * Indica se este utilizador vem antes do outro na classificação:
     * primeiro quem tem mais minutos totais, e em caso de empate pelo nome.
     * @param other: o utilizador com quem comparar.
     * @return true se este utilizador deve ser listado antes do outro.
     * @pre: other != null
     */
    public boolean comesBefore(User other) {
        return totalMinutes > other.totalMinutes
                || (totalMinutes == other.totalMinutes && name.compareTo(other.name) < 0);
    }
}