package com.github.alexthe666.citadel.animation;

public class Animation {
    private int id;
    private final int duration;

    private Animation(int duration) {
        this.duration = duration;
    }

    public static Animation create(int duration) {
        return new Animation(duration);
    }

    @Deprecated
    public static Animation create(int id, int duration) {
        Animation animation = create(duration);
        animation.id = id;
        return animation;
    }

    public int getID() { return id; }

    public int getDuration() { return duration; }
}
