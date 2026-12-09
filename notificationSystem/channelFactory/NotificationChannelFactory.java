package notificationSystem.channelFactory;

import notificationSystem.channels.Channel;
import notificationSystem.channels.EmailChannel;
import notificationSystem.channels.PushNotifChannel;
import notificationSystem.channels.SmsChannel;
import notificationSystem.enums.ChannelType;

public class NotificationChannelFactory {
    public Channel createChannel(ChannelType channelType) {
        if (channelType == ChannelType.EMAIL) {
            return new EmailChannel();
        } else if (channelType == ChannelType.SMS) {
            return new SmsChannel();
        } else if (channelType == ChannelType.PUSH_NOTIFICATION) {
            return new PushNotifChannel();
        } else {
            throw new IllegalArgumentException("Invalid channel type: " + channelType);
        }
    }
}
