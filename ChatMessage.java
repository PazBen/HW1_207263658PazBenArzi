package task1_;

import java.util.Date;

public class ChatMessage extends Message implements IDigital {

    private String chatRoomName;
    private boolean groupChat;

    public ChatMessage(String sender, String content, Date sendDate,
                       int importanceLevel, String chatRoomName, boolean groupChat)
            throws ChatMessageException {
        super(sender, content, sendDate, importanceLevel);
        setChatRoomName(chatRoomName);
        this.groupChat = groupChat;
    }

    public ChatMessage(String sender, String content, int importanceLevel,
                       String chatRoomName, boolean groupChat) throws ChatMessageException {
        this(sender, content, new Date(), importanceLevel, chatRoomName, groupChat);
    }

    public String getChatRoomName() {
        return chatRoomName;
    }

    public void setChatRoomName(String chatRoomName) throws ChatMessageException {
        if (chatRoomName == null || chatRoomName.trim().isEmpty())
            throw new ChatMessageException("Chat room name cannot be empty");
        this.chatRoomName = chatRoomName;
    }

    @Override
    public String printCommunicationMethod() {
        return " Sent via Chat Application";
    }

    @Override
    public String generatePreview() {
        String txt = content.length() > 20 ? content.substring(0, 20) + "..." : content;
        return "[Chat] " + sender + ": " + txt;
    }

    @Override
    public String toString() {
        return "ChatMessage{" +
                "sender='" + sender + '\'' +
                ", content='" + content + '\'' +
                ", sendDate=" + sendDate +
                ", importanceLevel=" + importanceLevel +
                ", chatRoomName='" + chatRoomName + '\'' +
                ", groupChat=" + groupChat +
                '}';
    }
}

