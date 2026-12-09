package notificationSystem.service;

import notificationSystem.core.Content;
import notificationSystem.core.Topic;
import notificationSystem.core.User;
import notificationSystem.repository.NotificationRepository;

public class NotificationService {
    private NotificationRepository notificationRepository;
    private Broker broker;
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
        broker = Broker.getInstance(notificationRepository);
    }

    public void addUserToTopic(User user, String topicId) {
        notificationRepository.addUserToTopic(user, topicId);
    }

    public void sendNotificationToTopic(Topic topic, Content message) {
        broker.dispatch(topic, message);
    }
}
