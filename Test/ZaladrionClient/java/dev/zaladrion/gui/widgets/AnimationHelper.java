package dev.zaladrion.gui.widgets;

public class AnimationHelper {
    public static float fixedSpeed(float speed, float frameRate) {
        if (frameRate <= 0) frameRate = 60;
        return speed / frameRate;
    }

    public static float staticEasing(float value, float target, float speed, float frameRate) {
        float step = fixedSpeed(speed, frameRate);
        if (value < target) {
            value += step;
            if (value > target) value = target;
        } else if (value > target) {
            value -= step;
            if (value < target) value = target;
        }
        return value;
    }

    public static float dynamicEasing(float value, float target, float speed, float frameRate) {
        return value + (target - value) * fixedSpeed(speed, frameRate);
    }
}
