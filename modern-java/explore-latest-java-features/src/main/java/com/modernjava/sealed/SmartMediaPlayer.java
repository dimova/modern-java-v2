package com.modernjava.sealed;

public sealed interface SmartMediaPlayer permits Car {
    String play();
}
