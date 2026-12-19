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


    }


}
