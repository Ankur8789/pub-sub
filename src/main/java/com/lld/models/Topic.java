package com.lld.models;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Topic {
    private String id;
    private String topicName;
    private String publisherId;

    private List<Subscriber> subscribers;

    // we can use a global executor service , but its fine
    private ExecutorService service;

    public Topic(String name, ExecutorService service) {
        this.id = UUID.randomUUID().toString();
        this.topicName = name;
        this.subscribers = new CopyOnWriteArrayList<>();
        this.service = service;
    }

    public void addSubsciber(Subscriber sub) {
        this.subscribers.add(sub);
    }

    public void notifyUsers(String message) {
        for (Subscriber subscriber : this.subscribers) {
            service.submit(() -> {
                subscriber.notify(message);
            });
        }
    }

}
