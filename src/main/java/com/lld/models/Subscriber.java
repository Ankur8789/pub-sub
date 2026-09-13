package com.lld.models;

import java.util.UUID;

public class Subscriber implements Observer{

    private String id;
    private SubType subType;
    private Notification notification;

    public Subscriber(SubType sub, Notification notification){
        this.id = UUID.randomUUID().toString();
        this.subType = sub;
        this.notification = notification;
    }

    public SubType getSubType(){
        return this.subType;
    }
    public String getId(){
        return this.id;
    }

    @Override
    public void notify(Message msg) {
        notification.notify(msg.getMessage());
    } 
}
