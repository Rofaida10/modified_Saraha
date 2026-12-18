
public class Message{
    final private int MESSAGE_ID;
    final private int SENDER_ID;
    final private int RECEIVER_ID;
    private String content;
    final private long TIME;

    public Message(int MESSAGE_ID, int SENDER_ID, int RECEIVER_ID, String content, long TIME){
        this.MESSAGE_ID = MESSAGE_ID;
        this.SENDER_ID = SENDER_ID;
        this.RECEIVER_ID = RECEIVER_ID;
        this.content = content;
        this.TIME = TIME;
    }
    public int getMESSAGE_ID() {return MESSAGE_ID;}

    public int getSENDER_ID() {
        return SENDER_ID;
    }

    public int getRECEIVER_ID() {
        return RECEIVER_ID;
    }

    public String getContent() {
        return content;
    }

    public long getTIME() {
        return TIME;
    }


}