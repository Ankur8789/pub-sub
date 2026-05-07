package com.lld;

import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.lld.models.NotificationType;
import com.lld.models.Publisher;
import com.lld.models.PublisherType;
import com.lld.models.Subscriber;
import com.lld.models.SubscriberType;
import com.lld.models.Topic;
import com.lld.services.PubSubService;

public class PubSub implements PubSubService {

    // instance of itself
    private static final PubSub pubSub = new PubSub();

    // repos
    private final ConcurrentHashMap<String, Publisher> publisherMap;
    private final ConcurrentHashMap<String, Subscriber> subscriberMap;
    private final ConcurrentHashMap<String, Topic> topicMap;

    // executor service
    private final ExecutorService executorService;

    public PubSub() {
        this.publisherMap = new ConcurrentHashMap<>();
        this.subscriberMap = new ConcurrentHashMap<>();
        this.topicMap = new ConcurrentHashMap<>();
        this.executorService = Executors.newCachedThreadPool();
    }

    public static PubSub getInstance() {
        return pubSub;
    }

    @Override
    public Publisher createPublisher(String name, PublisherType type) {
        Publisher publisher = Publisher.builder().id(UUID.randomUUID().toString()).name(name).publisherType(type)
                .topics(new ArrayList<>()).build();

        this.publisherMap.put(publisher.getId(), publisher);
        return publisher;
    }

    @Override
    public Subscriber createSubscriber(String name, String email, SubscriberType type,
            NotificationType notificationType) {
        Subscriber subscriber = new Subscriber(name, email, type, notificationType);
        this.subscriberMap.put(subscriber.getId(), subscriber);
        return subscriber;
    }

    @Override
    public Topic createTopic(Publisher pub, String name) {
        Topic topic = new Topic(name, executorService);
        this.topicMap.put(topic.getId(), topic);
        pub.addTopic(topic);
        return topic;
    }

    @Override
    public void addSubsciber(Subscriber sub, Topic topic) {
        topic.addSubsciber(sub);
    }

    @Override
    public void subscribe(Subscriber sub, Topic topic) {
        topic.addSubsciber(sub);
    }

    @Override
    public void unsubscribe(Subscriber sub, Topic topic) {
        // only one operation of deleting a sub from a topic
        topic.getSubscribers().remove(sub);
    }

    @Override
    public void publish(String message, Topic topic) {
        topic.notifyUsers(message);
    }

}
