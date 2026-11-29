// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.
// Grupo: 74290_XXXXX
// Autores: Francisco Gaspar (74290) e António Alves (75003)

import java.util.Scanner;

/**
 * Lê os comandos do sistema de bicicletas partilhadas GIRA e escreve os resultados.
 */
public class Main {

    //Comandos
    private static final String CMD_INSTALL = "install";
    private static final String CMD_ADD = "add";
    private static final String CMD_REGISTER = "register";
    private static final String CMD_PICKUP = "pickup";
    private static final String CMD_RETURN = "return";
    private static final String CMD_STATION = "station";
    private static final String CMD_PAY = "pay";
    private static final String CMD_TOP = "top";
    private static final String CMD_EXIT = "exit";

    //Mensagens: postos
    private static final String MSG_STATION_CREATED = "Station %s is available with %d docking stations.%n";
    private static final String MSG_STATION_EXISTS = "Station %s already exists.%n";
    private static final String MSG_STATION_INVALID = "Station %s cannot be created with %d docking stations.%n";
    private static final String MSG_STATION_NOT_FOUND = "Station %s not found.%n";
    private static final String MSG_STATION_FULL = "Station %s is full.%n";
    private static final String MSG_NO_DOCKS = "Station %s does not have available docks.%n";
    private static final String MSG_STATION_NO_BIKES = "Station %s has no bikes.%n";
    private static final String MSG_STATION_HEADER = "%s: %d/%d docks occupied.%n";
    private static final String MSG_STATION_BIKE = "%s, %d%%.%n";

    //Mensagens: bicicletas
    private static final String MSG_BIKE_ADDED = "Station %s now has bike %s in one of its docking stations.%n";
    private static final String MSG_BIKE_EXISTS = "Bike %s already exists.%n";
    private static final String MSG_UNLOCKED = "Bike %s unlocked.%n";
    private static final String MSG_NO_BIKE = "No bike available.%n";
    private static final String MSG_RETURNED = "Bike returned. Cost: %s euros.%n";

    //Mensagens: pessoas e dinheiro
    private static final String MSG_USER_REGISTERED = "User %s successfully registered with balance %s euros.%n";
    private static final String MSG_USER_EXISTS = "User %s already registered.%n";
    private static final String MSG_USER_NOT_REGISTERED = "User %s not registered.%n";
    private static final String MSG_USER_RIDING = "User %s already riding.%n";
    private static final String MSG_USER_NOT_RIDING = "User %s is not riding.%n";
    private static final String MSG_NO_BALANCE = "Insufficient balance.%n";
    private static final String MSG_INVALID_AMOUNT = "Invalid amount %s euros.%n";
    private static final String MSG_BALANCE = "%s has a balance of %s euros.%n";

    //Mensagens: top e fim
    private static final String MSG_NO_TRIPS = "No trips registered.%n";
    private static final String MSG_TOP_LINE = "%s, %d, %d minutes.%n";
    private static final String MSG_EXIT = "Application exited.%n";
    private static final String MSG_INVALID = "Invalid command.%n";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GiraSystem system = new GiraSystem();
        processCommands(input, system);
    }

    /**
     * Lê e executa comandos até ao comando exit.
     * @param input: o scanner com os comandos.
     * @param system: o sistema onde os comandos são executados.
     * @pre: input != null && system != null
     */
    public static void processCommands(Scanner input, GiraSystem system) {
        String command;
        do {
            command = input.next();
            switch (command) {
                case CMD_INSTALL -> processInstall(input, system);
                case CMD_ADD -> processAdd(input, system);
                case CMD_REGISTER -> processRegister(input, system);
                case CMD_PICKUP -> processPickup(input, system);
                case CMD_RETURN -> processReturn(input, system);
                case CMD_STATION -> processStation(input, system);
                case CMD_PAY -> processPay(input, system);
                case CMD_TOP -> processTop(system);
                case CMD_EXIT -> System.out.printf(MSG_EXIT);
                default -> {
                    input.nextLine();
                    System.out.printf(MSG_INVALID);
                }
            }
        } while (!command.equals(CMD_EXIT));
    }


    /**
     * Executa o comando install: cria um posto, ou escreve o motivo pelo qual não o faz.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processInstall(Scanner input, GiraSystem system) {
        String name = input.next();
        int numberPosts = input.nextInt();

        if (system.hasStation(name)) {
            System.out.printf(MSG_STATION_EXISTS, name);
        } else if (numberPosts < 1) {
            System.out.printf(MSG_STATION_INVALID,name,numberPosts);
        } else {
            system.addStation(name,numberPosts);
            System.out.printf(MSG_STATION_CREATED, name, numberPosts);
        }
    }

    /**
     * Executa o comando add: cria uma bicicleta num posto, ou escreve o motivo pelo qual não o faz.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processAdd(Scanner input, GiraSystem system) {
        String id = input.next();
        String name = input.next();

        if (system.hasBike(id)) {
            System.out.printf(MSG_BIKE_EXISTS, id);
        } else if (!system.hasStation(name)) {
            System.out.printf(MSG_STATION_NOT_FOUND, name);
        } else if (system.hasFullStation(name)) {
            System.out.printf(MSG_NO_DOCKS, name);
        } else {
            system.addBike(id, name);
            System.out.printf(MSG_BIKE_ADDED, name, id);
        }
    }

    /**
     * Executa o comando register: regista um utilizador (um saldo negativo passa a 0).
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processRegister(Scanner input, GiraSystem system) {
        String name = input.next();
        int money = input.nextInt();
        if( money < 0 )
            money = 0;
        if (system.hasUser(name)) {
            System.out.printf(MSG_USER_EXISTS, name);
        } else {
            system.addUser(name, money);
            System.out.printf(MSG_USER_REGISTERED, name, formatMoney(money));
        }
    }

    /**
     * Executa o comando pickup: desbloqueia a melhor bicicleta do posto para o utilizador,
     * ou escreve o primeiro motivo pelo qual não o faz.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processPickup(Scanner input, GiraSystem system) {
        String userName = input.next();
        String stationName = input.next();
        int minute = input.nextInt();

        if (!system.hasUser(userName)) {
            System.out.printf(MSG_USER_NOT_REGISTERED, userName);
        } else if (!system.hasStation(stationName)) {
            System.out.printf(MSG_STATION_NOT_FOUND, stationName);
        } else if (system.hasUserHaveBike(userName)) {
            System.out.printf(MSG_USER_RIDING, userName);
        } else if (!system.hasMinimumMoney(userName)) {
            System.out.printf(MSG_NO_BALANCE);
        } else if (!system.hasBikeBattery(stationName, minute)) {
            System.out.printf(MSG_NO_BIKE);
        } else {
            String bikeId =  system.pickupBike(userName, stationName, minute);
            System.out.printf(MSG_UNLOCKED, bikeId);
        }
    }

    /**
     * Executa o comando return: arruma a bicicleta do utilizador no posto e escreve
     * o custo, ou escreve o primeiro motivo pelo qual não o faz.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processReturn(Scanner input, GiraSystem system) {
        String userName = input.next();
        String stationName = input.next();
        int minutes = input.nextInt();

        if (!system.hasUser(userName)) {
            System.out.printf(MSG_USER_NOT_REGISTERED, userName);
        } else if (!system.hasStation(stationName)) {
            System.out.printf(MSG_STATION_NOT_FOUND, stationName);
        } else if (!system.hasUserHaveBike(userName)) {
            System.out.printf(MSG_USER_NOT_RIDING, userName);
        } else if (system.hasFullStation(stationName)) {
            System.out.printf(MSG_STATION_FULL, stationName);
        } else {
            int cost = system.returnBike(userName, stationName, minutes);
            System.out.printf(MSG_RETURNED, formatMoney(cost));
        }
    }

    /**
     * Executa o comando station: escreve o estado do posto no minuto dado.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processStation(Scanner input, GiraSystem system) {
        String stationName = input.next();
        int minutes = input.nextInt();

        if (!system.hasStation(stationName)) {
            System.out.printf(MSG_STATION_NOT_FOUND, stationName);
        } else if (!system.hasBikeInStation(stationName)) {
            System.out.printf(MSG_STATION_NO_BIKES, stationName);
        } else {
            System.out.printf(MSG_STATION_HEADER, stationName, system.occupiedDocks(stationName), system.capacity(stationName));
            BikeIterator it = system.stationBikes(stationName, minutes);
            while(it.hasNext()) {
                Bike bike = it.next();
                System.out.printf(MSG_STATION_BIKE, bike.getId(), bike.batteryAt(minutes));
            }
        }
    }

    /**
     * Executa o comando pay: adiciona dinheiro ao saldo de um utilizador.
     * @param input: o scanner posicionado a seguir ao comando.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processPay(Scanner input, GiraSystem system) {
        String name = input.next();
        int amount = input.nextInt();

        if (!system.hasUser(name)) {
            System.out.printf(MSG_USER_NOT_REGISTERED, name);
        } else if (amount <= 0) {
            System.out.printf(MSG_INVALID_AMOUNT, formatMoney(amount));
        } else {
            system.changeBalance(name,amount);
            System.out.printf(MSG_BALANCE, name, formatMoney(system.getBalance(name)));
        }
    }


    /**
     * Executa o comando top: escreve os utilizadores com mais viagens, ou que não há nenhuma.
     * @param system: o sistema onde o comando é executado.
     */
    private static void processTop(GiraSystem system) {
        if (!system.hasTrips()) {
            System.out.printf(MSG_NO_TRIPS);
        } else {
            UserIterator it = system.topUsers();
            while (it.hasNext()) {
                User user = it.next();
                System.out.printf(MSG_TOP_LINE, user.getName(), user.getTrips(), user.getTotalMinutes());
            }
        }
    }

    /**
     * Converte um valor em cêntimos para euros com duas casas decimais, por exemplo -50 dá -0.50.
     * @param cents: o valor, em cêntimos.
     * @return o valor em euros, como texto.
     */
    private static String formatMoney(int cents){
        String sign = "";
        if( cents < 0) {
            sign =  "-";
            cents = -cents;
        }
        int euros = cents / 100;
        int rest = cents % 100;
        return String.format("%s%d.%02d", sign , euros , rest );
    }

}