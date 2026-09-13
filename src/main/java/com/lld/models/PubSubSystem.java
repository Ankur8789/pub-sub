package com.lld.models;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import  com.lld.services.*;

public class PubSubSystem implements  PubSubService, CreationalService{

    // singleton instance
    private static final PubSubSystem pubSubSystem = new PubSubSystem();

    // sub factory
    private SubFactory subFactory;

    // 0persistence
    private ConcurrentHashMap<String, Publisher> publisherMap;
    private ConcurrentHashMap<String, Subscriber> subscriberMap;
    private ConcurrentHashMap<String, Topic> topicMap;

    // executor service
    private ExecutorService executor;


    private PubSubSystem(){
        this.subFactory = new SubFactory();
        this.publisherMap = new ConcurrentHashMap<>();
        this.subscriberMap = new ConcurrentHashMap<>();
        this.topicMap = new ConcurrentHashMap<>();
        this.executor = Executors.newCachedThreadPool(); 
    }

    public static PubSubSystem getInstance(){
        return pubSubSystem;
    }


    @Override
    public Publisher createPublisher(String name) {
        Publisher p =  new Publisher(name);
        this.publisherMap.put(p.getID(), p);
        return p;
    }

    @Override
    public Subscriber createSubscriber(SubType sub) {
        Subscriber s =  subFactory.createSub(sub);
        this.subscriberMap.put(s.getId(), s);
        return s;
    }

    @Override
    public Topic createTopic(String pubId, String desc) {
        Publisher publisher = this.publisherMap.get(pubId);
        Topic topic = new Topic(desc);
        publisher.addTopic(topic);
        topicMap.put(topic.getId(), topic);
        return topic;
    }

    @Override
    public void publish(Topic topic, String message) {
        Message msg = new Message(message);
        // if we want to save
        System.out.println("Message with Id" + msg.getId());
        topic.notify(msg, executor);
    }

    @Override
    public void subscribe(Topic topic, Subscriber subscriber) {
        topic.addSubscriber(subscriber);
    }

    @Override
    public void unsubscribe(Topic topic, Subscriber subscriber) {
       topic.removeSubscriber(subscriber);
    }
    
}
