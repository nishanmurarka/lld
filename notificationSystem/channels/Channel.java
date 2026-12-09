package notificationSystem.channels;

import notificationSystem.core.Content;
import notificationSystem.core.Topic;
import notificationSystem.core.User;

public interface Channel {
    void sendNotification(Content content, User user, Topic topic);
}
