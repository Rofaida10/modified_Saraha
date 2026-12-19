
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

    public ArrayList<User> getContactsSorted(User me) {
    ArrayList<User> list = new ArrayList<>(me.getContacts().values());

    for (int i = 0; i < list.size() - 1; i++) {

        for (int j = 0; j < list.size() - 1 - i; j++) {
            User first = list.get(j);
            User second = list.get(j + 1);

            int count1 = me.getMessageCount(first.getID());
            int count2 = me.getMessageCount(second.getID());

            if (count1 < count2) {          
                list.set(j, second);
                list.set(j + 1, first);
              
            }
        }
    }
    return list;
}

}
