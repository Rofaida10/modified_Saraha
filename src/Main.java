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
        Message m1 = new Message(1, 5, 2, "hello", 0);
        Message m2 = new Message(2, 5, 2, "how are you", 0);
        Message m3 = new Message(3, 7, 2, "good morning", 0);

        // 1) add to favorites
        System.out.println("--- add 3 messages ---");
        fav.add(m1);
        fav.add(m2);
        fav.add(m3);

        System.out.println("--- add message 2 again ---");
        fav.add(m2);

        // 2) view all favorites
        System.out.println("--- all favorites ---");
        fav.viewAll();

        // 3) remove the oldest favorite
        System.out.println("--- remove oldest ---");
        Message removed = fav.removeOldest();
        if (removed != null) {
            System.out.println("Removed oldest favorite: " + removed.getContent());
        }
        fav.viewAll();

        // 4) remove a favorite by id
        System.out.println("--- remove message 3 ---");
        fav.remove(3);
        fav.viewAll();

        System.out.println("--- remove message 99 (does not exist) ---");
        fav.remove(99);

        // 5) empty the list and view it
        System.out.println("--- remove the last one ---");
        fav.removeOldest();
        fav.viewAll();

    }


}
