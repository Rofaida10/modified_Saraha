public class Main {
    public static void main(String[] args) {
        AccountManager am = new AccountManager();

        // بند 1: register / login
        User ali  = am.register("Ali", "123");
        User sara = am.register("Sara", "abc");
        System.out.println(am.register("Ali", "x"));        // المفروض null (مكرر)
        System.out.println(am.login("Ali", "123") != null); // المفروض true
        System.out.println(am.login("Ali", "bad"));         // المفروض null

        // بند 2: add contact
        System.out.println(am.addContact(sara, ali.getID())); // false (لسه مبعتلهاش)

        // محاكاة إرسال رسالة (لحد ما زميلك يخلص send)
        Message m = new Message(1, ali.getID(), sara.getID(), "hi", System.currentTimeMillis());
        ali.pushSentMessage(m);
        sara.addReceivedMessage(m);

        System.out.println(am.addContact(sara, ali.getID())); // true

        // بند 3: remove contact
        System.out.println(sara.removeContact(ali.getID()));        // true
        System.out.println(sara.getReceivedFrom(ali.getID()).size()); // 1 (الرسالة لسه موجودة)

        // بند 6: search
        am.addContact(sara, ali.getID());
        User found = am.searchContact(sara, "ali");
        System.out.println(found != null ? found.getUSERNAME() : "NOT FOUND"); // Ali
        System.out.println(am.searchContact(sara, "zzz") == null ? "NOT FOUND" : "found"); // NOT FOUND
    }
}
