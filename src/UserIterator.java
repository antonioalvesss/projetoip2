public class UserIterator {

private final  User[] users;
private final int userCount;
private int current;

public UserIterator( User[] users, int userCount){
    this.users = users;
    this.userCount = userCount;
    current = 0;
}

public boolean hasNext(){
    return current < userCount;
}

public User next(){
    return users[current++];
}

}
