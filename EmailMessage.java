package task1_;

import java.util.ArrayList;
import java.util.Date;

public class EmailMessage extends Message implements IDigital {

    private String subject;
    private ArrayList<File> attachments;

    public EmailMessage(String sender, String content, Date sendDate,
                        int importanceLevel, String subject, ArrayList<File> attachments) {
        super(sender, content, sendDate, importanceLevel);
        setSubject(subject);
        this.attachments = (attachments != null) ? new ArrayList<>(attachments) : new ArrayList<>();
    }

    public EmailMessage(String sender, String content, int importanceLevel, String subject) {
        this(sender, content, new Date(), importanceLevel, subject, null);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty())
            throw new IllegalArgumentException("Subject cannot be empty");
        this.subject = subject;
    }

    public ArrayList<File> getAttachments() {
        return new ArrayList<>(attachments);
    }

    @Override
    public String printCommunicationMethod() {
        return " Sent via Email Server";
    }

    @Override
    public String generatePreview() {
        return "[Email] Subject: " + subject + " | From: " + sender;
    }

    public void addAttachment(File f) {
        if (f != null) attachments.add(f);
    }

    public void removeAttachment(File f) throws AttachmentException {
        boolean removed = attachments.removeIf(a -> a.equals(f));
        if (!removed) throw new AttachmentException("Attachment not found: " + f.getFileName());
    }

    @Override
    public String toString() {
        return "EmailMessage{" +
                "sender='" + sender + '\'' +
                ", content='" + content + '\'' +
                ", sendDate=" + sendDate +
                ", importanceLevel=" + importanceLevel +
                ", subject='" + subject + '\'' +
                ", attachments=" + attachments +
                '}';
    }
}

