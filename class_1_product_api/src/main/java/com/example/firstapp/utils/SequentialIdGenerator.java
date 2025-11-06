package com.example.firstapp.utils;

public class SequentialIdGenerator {
    private long id = 1;

    public SequentialIdGenerator() {}

    public long getOne()
    {
        return (this.id++);
    }
}
