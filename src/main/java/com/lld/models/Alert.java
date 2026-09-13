package com.lld.models;

public class Alert implements Notification{

    @Override
    public void notify(String message) {
        System.out.println("Alert !!!!!" + message);
    }
    
}
