package task1_;

import java.util.ArrayList;
import java.util.Date;

public abstract class Message {

    protected String sender;
    protected String content;
    protected Date sendDate;
    protected int importanceLevel;

    public Message(String sender, String content, Date sendDate, int importanceLevel) {
        setSender(sender);
        setContent(content);
        setSendDate(sendDate);
        setImportanceLevel(importanceLevel);
    }

    public Message(String sender, String content, int importanceLevel) {
        this(sender, content, new Date(), importanceLevel);
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        if (sender == null || sender.trim().isEmpty())
            throw new IllegalArgumentException("Sender cannot be empty");
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty())
            throw new IllegalArgumentException("Content cannot be empty");
        this.content = content;
    }

    public Date getSendDate() {
        return sendDate;
    }

    public void setSendDate(Date sendDate) {
        if (sendDate == null)
            throw new IllegalArgumentException("Send date cannot be null");
        this.sendDate = sendDate;
    }

    public int getImportanceLevel() {
        return importanceLevel;
    }

    public void setImportanceLevel(int importanceLevel) {
        if (importanceLevel < 1 || importanceLevel > 5)
            throw new IllegalArgumentException("Importance must be 1–5");
        this.importanceLevel = importanceLevel;
    }

    public boolean find(ArrayList<String> words) {
        if (words == null || words.isEmpty()) return false;
        String text = content.toLowerCase();
        for (String w : words) {
            if (w != null && !w.trim().isEmpty()) {
                if (text.contains(w.toLowerCase())) return true;
            }
        }
        return false;
    }

    public int countWords() {
        if (content == null || content.trim().isEmpty()) return 0;
        return content.trim().split("\\s+").length;
    }

    @Override
    public String toString() {
        return "Message{" +
                "sender='" + sender + '\'' +
                ", content='" + content + '\'' +
                ", sendDate=" + sendDate +
                ", importanceLevel=" + importanceLevel +
                '}';
    }

    public abstract String generatePreview();
}

