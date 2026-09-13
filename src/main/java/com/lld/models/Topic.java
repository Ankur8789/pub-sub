package com.lld.models;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

public class Topic {
    private String id;
    private List<Subscriber> subscribers;
    public String description;

    public Topic(String desc){
        this.id = UUID.randomUUID().toString();
        this.subscribers = new CopyOnWriteArrayList<>();
        this.description = desc;
    }

    public String getId(){
        return this.id;
    }

    public List<Subscriber> getSubs(){
        return this.subscribers;
    }

    public void addSubscriber(Subscriber sub){
        this.subscribers.add(sub);
    }

    public void removeSubscriber(Subscriber sub){
        this.subscribers.remove(sub);
    }

    public void notify(Message message, ExecutorService executorService){
        for(Subscriber sub : this.subscribers){
            executorService.submit(() -> {
                sub.notify(message);
            });
        }
    }

}
