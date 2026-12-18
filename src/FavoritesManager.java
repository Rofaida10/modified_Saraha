import java.util.ArrayDeque;
import java.util.HashSet;

public class Favorite {
    private ArrayDeque<Message> favMessages = new ArrayDeque<>();
    private HashSet<Integer> favIDs = new HashSet<>();

    public void add(Message m) {
        if (favIDs.contains(m.getMESSAGE_ID())) {
            System.out.println("Already existed");
            return;
        }
        favIDs.add(m.getMESSAGE_ID());
        favMessages.addLast(m);
        System.out.println("Added to favorites");
    }

    public Message removeOldest() {
        Message m = favMessages.pollFirst();
        if (m != null) {
            favIDs.remove(m.getMESSAGE_ID());
        }
        return m;
    }
     public void remove(int messageID) {
        favMessages.remove(messageID); 
    }

    public void viewAll() {
        if (favMessages.isEmpty()) {
            System.out.println("No favorite messages");
            return;
        }
        for (Message m : favMessages) {
            System.out.println(m.getContent());
        }
    }

    public ArrayDeque<Message> getAll() {
        return favMessages;
    }
}
