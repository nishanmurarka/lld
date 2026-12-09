package notificationSystem.core;

import java.util.Set;
import notificationSystem.enums.ChannelType;

public class User {
    private String id;
    private String name;
    private Set<ChannelType> channelPreferences;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setChannelPreferences(Set<ChannelType> channelPreferences) {
        this.channelPreferences = channelPreferences;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<ChannelType> getChannelPreferences() {
        return channelPreferences;
    }
}
