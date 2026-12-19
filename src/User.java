

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class User {
   private final int ID;
   private final String USERNAME;
    private String password;

    private HashMap<Integer, User> contacts = new HashMap<>();
    private ArrayDeque<Message> sentMessages = new ArrayDeque<>();
    private HashMap<Integer, ArrayList<Message>> receivedMessages = new HashMap<>();
    private HashMap< Integer, Integer> messageCounts = new HashMap<>();
    private HashMap<Integer, Message> receivedByID = new HashMap<>(); //search for messageID
    private Favorite favorites = new Favorite();    //objec t of fav
   

    public User(int ID, String USERNAME, String password){
        this.ID = ID;
        this.USERNAME = USERNAME;
        this.password = password;
    }

    // Methods  getters

    public int getID() {return ID;}
    public String getUSERNAME() { return USERNAME;}
    public String getPassword() { return password;}

    // contacts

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
        return contacts.get(contactID);
    }

    public HashMap<Integer, User> getContacts(){
        return contacts;
    }

    // sent messages
     //somaya
    public void pushSentMessage(Message m){
        sentMessages.addLast(m);
        changeCount(m.getRECEIVER_ID(), +1);
    }
 //somaya
    public Message popLastSentMessage(){
        Message removed = sentMessages.pollLast();
        if (removed != null){
            changeCount(removed.getRECEIVER_ID(), -1);
        }
         return removed;
    }
//somaya
    public ArrayDeque<Message> getSentMessages() {
        return sentMessages;
    }

    // received messages
//somaya
    public void addReceivedMessage(Message m){
        int senderID = m.getSENDER_ID();
        ArrayList<Message> list = receivedMessages.get(senderID);
        if (list == null){
            list = new ArrayList<>();
            receivedMessages.put(senderID, list);
            
        }
        list.add(m);
        receivedByID.put(m.getMESSAGE_ID(), m);  // fav getMessageID
        changeCount(senderID, +1);
    }
//somaya
    public void removeReceivedMessage(Message m){
        int senderID = m.getSENDER_ID();
        ArrayList<Message> list = receivedMessages.get(senderID);
        if (list != null && list.remove(m)){
            if (list.isEmpty()){
                receivedMessages.remove(senderID);
            }
            receivedByID.remove(m.getMESSAGE_ID());  //fav     
            favorites.remove(m.getMESSAGE_ID()); //fav
            changeCount(senderID, -1);
        }
    }
//somaya
    public boolean hasReceivedFrom(int senderID){

        return receivedMessages.containsKey(senderID);
    }
    //somaya
    public ArrayList<Message> getReceivedFrom(int senderID){
        ArrayList<Message> list = receivedMessages.get(senderID);
        if(list == null){
            return new ArrayList<>();
        }
        return list;
    }


    // Message count
    //somaya
    public int getMessageCount(int otherID){
        return messageCounts.getOrDefault(otherID, 0);
    }
    private void changeCount(int otherID, int change){
        int newCount = getMessageCount(otherID)+ change;
        if (newCount<=0){
            messageCounts.remove(otherID);
        } else{
            messageCounts.put(otherID, newCount);
        }
    }
}


