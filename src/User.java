/**
 * User.java
 * Represents one registered user of Modified-Saraha.
 * Holds the user's ID, username, password, and the set of contact IDs.
 * Shared class: its fields are agreed on by all three team members.
 */

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class User{
    final private int ID;
    final private String USERNAME;
    private String password;

    private HashMap<Integer, User> contacts = new HashMap<>();
    private ArrayDeque<Message> sentMessages = new ArrayDeque<>();
    private Hashmap<Integer, ArrayList<Message>> receivedMessages = new HashMap<>();
    private HashMap< Integer, Integer> MessageCounts = new HashMap<>();

    public User(int ID, String USERNAME, String password){
        this.ID = ID;
        this.USERNAME = USERNAME;
        this.password = password;
    }

    // Methods  getters

    public int getID() {return ID;}
    public String getUSERNAME() { return USERNAME;}
    public String getPassword() { return password;}

    public void addContact(User contact){
        contacts.put(contact.getID(), contact);
    }


    public boolean removeContact(int contactID){
        return contacts.remove(contactID) != null;
    }

    public boolean isContact(int contactID){
        return contacts.containsKey(contactID);
    }

    public User getContact(int contactID){
        return contact.get(contactID);
    }
    public HashMap<Integer, User> getContacts(){
        return contacts;
    }

    public void pushSentMessage(Message m){
        sentMessages.addLast(m);
        changecount(m.getRECEIVER_ID(), +1);
    }
}

