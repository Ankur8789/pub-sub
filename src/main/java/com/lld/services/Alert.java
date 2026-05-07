package com.lld.services;

public class Alert implements Notification {

    @Override
    public void notifyMessage(String message) {
        System.out.printf("!!! [ALERT] : '%s' !!!%n", message);
    }

}
