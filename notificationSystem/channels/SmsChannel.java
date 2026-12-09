package notificationSystem.channels;
import notificationSystem.core.Content;
import notificationSystem.core.Topic;
import notificationSystem.core.User;

public class SmsChannel implements Channel {
    @Override
    public void sendNotification(Content content, User user, Topic topic) {
        // Implement SMS sending logic here
        System.out.println("Sending SMS to user: " + user.getId() + " with content: " + content.getTitle() + " for topic: " + topic.getName());
    }
}
