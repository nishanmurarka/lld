package notificationSystem.service;

import notificationSystem.repository.NotificationRepository;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

import notificationSystem.channelFactory.NotificationChannelFactory;
import notificationSystem.core.Content;
import notificationSystem.core.NotificationTask;
import notificationSystem.core.Topic;
import notificationSystem.enums.ChannelType;

public class Broker {
    private NotificationRepository notificationRepository;
    private final BlockingQueue<NotificationTask> taskQueue;
    private final ExecutorService executorService;
    private final NotificationChannelFactory notificationChannelFactory;
    private volatile boolean running = true;
    
    private Broker(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
        this.notificationChannelFactory = new NotificationChannelFactory();
        this.taskQueue = new LinkedBlockingQueue<>();
        this.executorService = Executors.newFixedThreadPool(10);
        for(int i = 0; i < 10; i++) {
            executorService.submit(this::processQueue);
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            running = false;
            executorService.shutdownNow();
        }));
    }

    public static Broker getInstance(NotificationRepository notificationRepository) {
        return new Broker(notificationRepository);
    }

    public void dispatch(Topic topic, Content message) {
        NotificationTask task = new NotificationTask(topic, message);
        taskQueue.offer(task);
    }

    public void processQueue(){
        while(running && !Thread.currentThread().isInterrupted()){
            try {
                NotificationTask task = taskQueue.take();
                processTask(task);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void processTask(NotificationTask task) {
        for (var user : notificationRepository.getUsersForTopic(task.getTopic().getId())) {
            task.setUser(user);
            for (ChannelType channelType : user.getChannelPreferences()) {
                notificationChannelFactory.createChannel(channelType).sendNotification(task.getContent(), user, task.getTopic());
            }
        }
    }


}
