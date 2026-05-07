package com.lld.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Publisher {
    private String id;
    private String name;
    private PublisherType publisherType;
    private List<Topic> topics;

    public Publisher(String name, PublisherType type) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.publisherType = type;
        this.topics = new ArrayList<>();
    }

    public Publisher() {
        this.topics = new ArrayList<>();
    }

    public void addTopic(Topic topic) {
        this.topics.add(topic);
    }
}
