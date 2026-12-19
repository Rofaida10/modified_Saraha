import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        AccountManager am = new AccountManager();
        // Rofaida
        User Rofaida = new User(1, "Rofaida", "Password");
        Rofaida = am.register("Rofaida", "Password");
        User Sara= am.register("Sara", "1234");
         System.out.println(am.register("Rofaida", "Password"));//null
        System.out.println(am.register("Menna", "123")); // user hash
        System.out.println(am.login("Menna", "123") != null); // user
        System.out.println(am.login("Menna", "123456")); // null

        System.out.println(am.addContact(Rofaida, Sara.getID())); //false

        Message m = new Message(1, Sara.getID(), Rofaida.getID(), "Hiii", System.currentTimeMillis());
        Sara.pushSentMessage(m);
        Rofaida.addReceivedMessage(m);
        System.out.println(am.addContact(Rofaida, Sara.getID())); //true
        System.out.println(m.getContent());

        Rofaida.removeContact(Sara.getID());
        System.out.println(Rofaida.getReceivedFrom(Sara.getID()).size());

        am.addContact(Rofaida, Sara.getID());
        System.out.println(am.searchContact(Rofaida, "Sara").getUSERNAME());
        am.searchContact(Rofaida, "Menna");
        //
        Favorite fav = new Favorite();

        // three messages (id, senderId, receiverId, content, time)
        Message m1 = new Message(1, 5, 2, "Shahd", 0);
        Message m2 = new Message(2, 5, 2, "how are you", 0);
        Message m3 = new Message(3, 7, 2, "Javaaaaaa", 0);

        // 1) add to favorites
        System.out.println(" add 3 messages ");
        fav.add(m1);
        fav.add(m2);
        fav.add(m3);

        System.out.println("add message 3 again");
        fav.add(m3);


        System.out.println("all favorites ");
        fav.viewAll();

        System.out.println("remove oldest ");
        Message removed = fav.removeOldest();
        if (removed != null) {
            System.out.println("Removed oldest favorite: " + removed.getContent());
        }
        fav.viewAll();


        System.out.println(" remove message 3 ");
        fav.remove(3);
        fav.viewAll();

        System.out.println(" remove message 99 (does not exist)");
        fav.remove(99);


        System.out.println("remove the last one ");
        fav.removeOldest();
        fav.viewAll();

        //Somaya
        HashMap<Integer, User> users = new HashMap<>();
        users.put(1, new User(1, "ahmed", "123"));
        users.put(2, new User(2, "mona", "123"));

        MessageManager mm = new MessageManager(users);

        mm.sendMessage(1, 2, "hello");
        mm.sendMessage(1, 2, "bye");

        System.out.println("view sent:");
        mm.viewSentMessages(1);           // bye ثم hello

        System.out.println("view received:");
        mm.viewReceivedFromContact(2, 1); // hello ثم bye

        System.out.println("undo:");
        mm.undoLastSentMessage(1);        // bye تتمسح
        mm.viewSentMessages(1);           // hello بس
        mm.viewReceivedFromContact(2, 1); // hello بس
    }
}
