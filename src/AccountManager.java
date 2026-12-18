
import java.util.HashMap;

public class AccountManager{

    private final HashMap<Integer, User> users = new HashMap<>();
    private int nextID = 1;

     private User findByUsername(String username){
         for (User u: users.values()){
             if (u.getUSERNAME().equalsIgnoreCase(username)){
                 return u;
             }

         }
         return null;

    }
    public User register(String username, String password){
        if( username.isEmpty() || password.isEmpty()){
            return null;
        }
        if (findByUsername(username) != null) {
            return null;
        }
        User user = new User(nextID, username, password);
        nextID++;
        users.put(user.getID(), user);
        return user;
    }

    public User login(String username, String password){
    User user = findByUsername(username);
    if(user!= null && user.getPassword().equals(password)){
        return user;
    }
    return null;
    }


    public boolean addContact(User me, int otherID){
        User other = users.get(otherID);
        if (other == null || !me.hasReceivedFrom(otherID)){
            return false;
        }
        me.addContact(other);
        return true;
        }


        //
    public User searchContact(User me, String username){
        for (User contact : me.getContacts().values()){
            if(contact.getUSERNAME().equalsIgnoreCase(username)){
                return contact;
            }

        }
        System.out.println("NOT FOUND");
        return null;
        }

}