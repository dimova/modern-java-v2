package com.modernjava.sealed;

public sealed class Car extends Vehicle
        implements SmartMediaPlayer
        permits SportsCar {

    @Override
    public String start() {

        return "Car is starting";
    }

    @Override
    public String play() {
        return "Playing media in Car";
    }
}
