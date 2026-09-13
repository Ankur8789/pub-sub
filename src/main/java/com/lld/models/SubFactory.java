package com.lld.models;

public class SubFactory {
    public Subscriber createSub(SubType subtype){
        if(subtype.equals(SubType.MSG)){
            return  new Subscriber(subtype, new Notify());
        }else{
            return new Subscriber(subtype, new Alert());
        }
    }
}
