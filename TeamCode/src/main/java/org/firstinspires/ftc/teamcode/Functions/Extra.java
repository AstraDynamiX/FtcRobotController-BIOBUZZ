package org.firstinspires.ftc.teamcode.Functions;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class Extra
{
    public static double GRAV_ACCEL = 386.4; //Q: what weir unit is this? it's not inches, in inches it should be 386.09 according to google


    public static final PoseFactory poseFactory = PoseFactory.degrees();
    /*
    * The following poses are to be used whenever they are required.
    * The UP/DOWN part means if they are UP or Down at the begging of
    * the match (the basket which is UP starts with 3 nectar inside)
    * */
    public static Pose UP_RED_HIVE_POSE = poseFactory.of(58, 60, 0);
    public static Pose DOWN_RED_HIVE_POSE = poseFactory.of(58, 80, 0);
    public static Pose UP_BLUE_HIVE_POSE = poseFactory.of(84, 80, 0);
    public static Pose DOWN_BLUE_HIVE_POSE = poseFactory.of(84, 60, 0);


    // Convert 0 - 360 degree range angles to -180 - 180
    public static double WrapAngle(double angle)
    {
        return Math.atan2(Math.sin(angle), Math.cos(angle));
    }

    // Ensure angles stay between 0 and 360
    public static double NormalizeAngle(double angle)
    {
        angle %= 2 * Math.PI;
        while (angle < 0) angle += 2 * Math.PI;
        return angle;
    }

    // Calculates actual target angle when fed target is wrapped, but feedback angle is not
    // (ex. joystick input is wrapped, servo encoder isn't)
    public static double ComputeTargetAngle(double desiredAngle, double currentAngle)
    {
        double error = WrapAngle(desiredAngle - currentAngle);
        return currentAngle + error;
    }

    public static double clamp(double value, double min, double max)
    {
        return Math.min(max, Math.max(value, min));
    }

}
