package notificationSystem.repository;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

import notificationSystem.core.User;
import notificationSystem.enums.ChannelType;

public class InMemoryNotificationRepository implements NotificationRepository {
    Map<String, Set<ChannelType>> userChannelPreferences;
    Map<String, Set<User>> topicSubscribers;

    public InMemoryNotificationRepository() {
        userChannelPreferences = new ConcurrentHashMap<>();
        topicSubscribers = new ConcurrentHashMap<>();
    }

    @Override
    public void addUserToTopic(User user, String topicId) {
        topicSubscribers.computeIfAbsent(topicId, k -> new CopyOnWriteArraySet<>()).add(user);
    }

    @Override
    public Set<User> getUsersForTopic(String topicId) {
        return new HashSet<>(topicSubscribers.getOrDefault(topicId, Collections.emptySet()));
    }
}
