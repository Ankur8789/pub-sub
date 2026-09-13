package com.lld.services;

import com.lld.models.*;

public interface CreationalService {
    // creating stuff
    public Publisher createPublisher(String name);

    public Subscriber createSubscriber(SubType sub);

    public Topic createTopic(String pubId, String desc);
}
