package notificationSystem.repository;
import java.util.Set;

import notificationSystem.core.User;

public interface NotificationRepository {
    void addUserToTopic(User user, String topicId);

    Set<User> getUsersForTopic(String topicId);
}
