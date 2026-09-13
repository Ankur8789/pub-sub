package com.lld.models;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

public class Publisher {
   private String id;
   private String name;
   // general info
   private List<Topic> topics;
   
   public Publisher(String name){
       this.id = UUID.randomUUID().toString();
       this.name = name;
       this.topics = new CopyOnWriteArrayList<>();
       // to maintain no fuck ups
   }

   public String getID(){
       return this.id;
   }

   public List<Topic> getTopics(){
       return this.topics;
   }

   public void addTopic(Topic topic){
        this.topics.add(topic);
   }
}
