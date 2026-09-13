package com.lld.models;

import java.util.UUID;

public class Message {
    private String id;
    private String message;

    public  Message(String message){
        this.id = UUID.randomUUID().toString();
        this.message = message;
    }

    public String getId(){
        return id;
    }

    public String getMessage(){
        return message;
    }

}
