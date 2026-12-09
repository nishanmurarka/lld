package notificationSystem.channels;
import notificationSystem.core.Content;
import notificationSystem.core.Topic;
import notificationSystem.core.User;

public class EmailChannel implements Channel {
    @Override
    public void sendNotification(Content content, User user, Topic topic) {
        // Implement email sending logic here
        System.out.println("Sending email to user: " + user.getId() + " with content: " + content.getTitle() + " for topic: " + topic.getName());
    }
    
}
