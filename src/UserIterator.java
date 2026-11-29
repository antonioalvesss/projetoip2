// Nota: foi usada IA (Claude) como ferramenta de apoio: explicações, revisão e
// sugestões de código em várias partes do projecto.

/**
 * Iterador sobre os primeiros userCount utilizadores de um vetor de utilizadores.
 */
public class UserIterator {

    private final  User[] users;
    private final int userCount;
    private int current;

    /**
     * Construtor: cria um iterador posicionado antes do primeiro utilizador.
     * @param users: o vetor de utilizadores a percorrer.
     * @param userCount: o número de utilizadores no vetor.
     * @pre: users != null && 0 <= userCount <= users.length
     */
    public UserIterator( User[] users, int userCount){
        this.users = users;
        this.userCount = userCount;
        current = 0;
    }

    /**
     * Indica se ainda há utilizadores por percorrer.
     * @return true se for possível chamar next(); false no caso contrário.
     */
    public boolean hasNext(){
        return current < userCount;
    }

    /**
     * Devolve o próximo utilizador e avança.
     * @return o próximo utilizador.
     * @pre: hasNext()
     */
    public User next(){
        return users[current++];
    }

}