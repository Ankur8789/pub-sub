package com.lld.services;

import com.lld.models.*;

public interface PubSubService {
    // main functions of a pubsub service

    public void publish(Topic topic, String message);

    public void subscribe(Topic topic, Subscriber subscriber);

    public void unsubscribe(Topic topic, Subscriber subscriber);
}
