package notificationSystem.core;

public class NotificationTask {
    private Topic topic;
    private Content content;
    private User user;

    public NotificationTask(Topic topic, Content content) {
        this.topic = topic;
        this.content = content;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Topic getTopic() {
        return topic;
    }

    public Content getContent() {
        return content;
    }

    public User getUser() {
        return user;
    }
}
