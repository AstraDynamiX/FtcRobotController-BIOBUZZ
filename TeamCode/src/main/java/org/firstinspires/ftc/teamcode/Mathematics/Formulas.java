package org.firstinspires.ftc.teamcode.Mathematics;

import com.pedropathing.math.Pose;

public class Formulas {
    public static double clamp(double value, double min, double max){
        return Math.min(max, Math.max(value, min));
    }
    public static boolean isZero(double x){
        return x < 1e-11;
    }
    public static boolean tolerantEquals(double x, double y, double tolerance){
        return Math.abs(x-y)<tolerance;
    }
    public static double computeShotPower(Pose p){
        return 0;
    }
}
