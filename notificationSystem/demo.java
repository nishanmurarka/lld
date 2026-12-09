package notificationSystem;

import java.util.HashSet;

import notificationSystem.core.Content;
import notificationSystem.core.Topic;
import notificationSystem.core.User;
import notificationSystem.enums.ChannelType;
import notificationSystem.repository.InMemoryNotificationRepository;
import notificationSystem.service.NotificationService;

public class demo {
    public static void main(String[] args) {
        System.out.println("Notification System Demo");
        Topic topic1 = new Topic("1", "Sports");
        Topic topic2 = new Topic("2", "Technology");

        User user1 = new User("1", "Alice");
        User user2 = new User("2", "Bob");

        user1.setChannelPreferences(new HashSet<>(java.util.Arrays.asList(ChannelType.EMAIL, ChannelType.SMS)));
        user2.setChannelPreferences(new HashSet<>(java.util.Arrays.asList(ChannelType.SMS, ChannelType.PUSH_NOTIFICATION)));

        NotificationService service = new NotificationService(new InMemoryNotificationRepository());

        service.addUserToTopic(user1, topic1.getId());
        service.addUserToTopic(user1, topic2.getId());
        service.addUserToTopic(user2, topic1.getId());

        service.sendNotificationToTopic(topic1, new Content("C1","New Tech Product Launch", "Check out the latest tech product launched today!"));
    }
}
