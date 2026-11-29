// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * Uma bicicleta elétrica cuja bateria carrega quando está no posto e descarrega em viagem.
 */
public class Bike {
    private static final int MAX_BATTERY = 100;
    private static final int MIN_BATTERY = 20;
    private static final int MINUTES_PER_PERCENT = 5;
    private final String id;
    private int battery;
    private int minutesStart;


    /**
     * Construtor: cria uma bicicleta com a bateria cheia.
     * @param id: o identificador único da bicicleta.
     * @pre: id != null
     */
    public Bike(String id) {
        this.id = id;
        battery = MAX_BATTERY;
        minutesStart = 0;
    }


    /**
     * Devolve o minuto do último início ou fim de viagem da bicicleta.
     * @return o minuto da última mudança de estado.
     */
    public int getMinutesStart() {
        return minutesStart;
    }


    /**
     * Devolve a bateria guardada na última mudança de estado da bicicleta.
     * @return a percentagem de bateria na última mudança de estado.
     */
    public int getBattery() {
        return battery;
    }


    /**
     * Devolve o identificador da bicicleta.
     * @return o identificador da bicicleta.
     */
    public String getId() {
        return id;
    }

    /**
     * Devolve a bateria no minuto dado, carregando 1% por minuto até 100%.
     * @param minute: o minuto em que a bateria é observada.
     * @return a percentagem de bateria nesse minuto.
     * @pre: minute >= getMinutesStart() e a bicicleta está no posto
     */
    public int batteryAt(int minute) {
        return battery + Math.min(MAX_BATTERY - battery, minute - minutesStart);
    }


    /**
     * Indica se a bicicleta tem bateria suficiente para ser levantada no minuto dado.
     * @param minute: o minuto em que a bicicleta seria levantada.
     * @return true se a bateria nesse minuto for pelo menos a bateria mínima.
     * @pre: minute >= getMinutesStart() e a bicicleta está no posto
     */
    public boolean isAvailable(int minute) {
        return batteryAt(minute) >= MIN_BATTERY;
    }


    /**
     * Inicia uma viagem, guardando a bateria no minuto dado.
     * @param minute: o minuto em que a viagem começa.
     * @pre: minute >= getMinutesStart() e a bicicleta está no posto
     */
    public void startRide(int minute) {
        battery = batteryAt(minute);
        minutesStart = minute;
    }


    /**
     * Termina uma viagem, retirando 1% de bateria por cada 5 minutos completos (nunca abaixo de 0).
     * @param minute: o minuto em que a viagem termina.
     * @pre: minute > getMinutesStart() e a bicicleta está em viagem
     */
    public void endRide(int minute) {
        int duration = minute - minutesStart;
        battery = Math.max(0, battery - duration / MINUTES_PER_PERCENT);
        minutesStart = minute;
    }


    /**
     * Indica se esta bicicleta vem antes da outra: mais bateria primeiro, empates pelo identificador.
     * @param other: a bicicleta com a qual comparar.
     * @param minute: o minuto em que as baterias são comparadas.
     * @return true se esta bicicleta deve ser listada ou levantada antes da outra.
     * @pre: other != null e o minuto não é anterior à última mudança de estado de ambas
     */
    public boolean comesBefore(Bike other, int minute) {
        int current = batteryAt(minute);
        int otherBattery = other.batteryAt(minute);
        return current > otherBattery ||
                (current == otherBattery && id.compareTo(other.id) < 0);

    }
}