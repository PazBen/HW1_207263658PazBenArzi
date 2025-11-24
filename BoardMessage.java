package task1_;

import java.util.Date;

public class BoardMessage extends Message {

    private PriorityType priority;
    private String category;

    public BoardMessage(String sender, String content, Date sendDate,
                        int importanceLevel, PriorityType priority, String category) {
        super(sender, content, sendDate, importanceLevel);
        setPriority(priority);
        setCategory(category);
    }

    public BoardMessage(String sender, String content, int importanceLevel, String category) {
        this(sender, content, new Date(), importanceLevel, PriorityType.REGULAR, category);
    }

    public PriorityType getPriority() {
        return priority;
    }

    public void setPriority(PriorityType priority) {
        if (priority == null)
            throw new IllegalArgumentException("Priority cannot be null");
        this.priority = priority;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty())
            throw new IllegalArgumentException("Category cannot be empty");
        this.category = category;
    }

    public boolean isUrgent() {
        return priority == PriorityType.URGENT || priority == PriorityType.HIGH;
    }

    @Override
    public String generatePreview() {
        String text = content.length() > 15 ? content.substring(0, 15) + "..." : content;
        return "[Board] " + sender + ": " + text;
    }

    @Override
    public String toString() {
        return "BoardMessage{" +
                "sender='" + sender + '\'' +
                ", content='" + content + '\'' +
                ", sendDate=" + sendDate +
                ", importanceLevel=" + importanceLevel +
                ", priority=" + priority +
                ", category='" + category + '\'' +
                '}';
    }
}

