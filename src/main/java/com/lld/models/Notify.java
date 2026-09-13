package com.lld.models;

public class Notify implements Notification{

    @Override
    public void notify(String message) {
       System.out.println("Notifying u -> "+ message);
    }
    
}
