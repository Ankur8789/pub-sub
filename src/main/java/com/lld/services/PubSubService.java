package com.lld.services;

import com.lld.models.*;

public interface PubSubService {
    public Publisher createPublisher(String name, PublisherType type);

    public Subscriber createSubscriber(String name, String email, SubscriberType type,
            NotificationType notificationType);

    public Topic createTopic(Publisher pub, String name);

    public void addSubsciber(Subscriber sub, Topic topic);

    public void subscribe(Subscriber sub, Topic topic);

    public void unsubscribe(Subscriber sub, Topic topic);

    public void publish(String message, Topic topic);

}
