package com.lld.services;

public class News implements Notification {

    @Override
    public void notifyMessage(String message) {
        System.out.printf("[Subscriber] received message '%s'%n", message);
    }

}
